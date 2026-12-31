package com.taobao.idlefish.y.runtime.api

import androidx.annotation.VisibleForTesting
import com.taobao.idlefish.y.Idlefish
import com.taobao.idlefish.y.core.debug.DebugHooks
import com.taobao.idlefish.y.engine.JavaScriptEngine
import com.taobao.idlefish.y.engine.ScriptEngine
import com.taobao.idlefish.y.execution.ExecutionConfig
import com.taobao.idlefish.y.execution.ScriptExecution
import com.taobao.idlefish.y.rhino.extension.IterableExtensions.toNativeArray
import com.taobao.idlefish.y.runtime.ScriptRuntime
import com.taobao.idlefish.y.script.AutoFileSource
import com.taobao.idlefish.y.script.JavaScriptSource
import com.taobao.idlefish.y.script.ScriptLaunchSourceFactory
import com.taobao.idlefish.y.script.ScriptSource
import com.taobao.idlefish.y.script.StringScriptSource
import com.taobao.idlefish.y.script.TypeScriptStringSource
import org.mozilla.javascript.NativeArray

/**
 * Created by Stardust on Aug 4, 2017.
 * Transformed by SuperMonster003 on Oct 26, 2024.
 */
class Engines(private val mScriptRuntime: ScriptRuntime) {

    private lateinit var mScriptEngine: JavaScriptEngine

    val engines: Set<ScriptEngine<out ScriptSource?>>
        get() = Idlefish.instance.scriptEngineService.engines

    fun setCurrentEngine(engine: JavaScriptEngine) {
        check(!::mScriptEngine.isInitialized)
        mScriptEngine = engine
    }

    fun myEngine(): JavaScriptEngine = mScriptEngine

    fun execScript(name: String, script: String, config: ExecutionConfig): ScriptExecution {
        return execScriptInternal(name, script, DebugHooks.markChild(callerEngine(), config))
    }

    fun execScriptFile(path: String, config: ExecutionConfig?): ScriptExecution {
        val launch = ScriptLaunchSourceFactory.createPathLaunch(mScriptRuntime.files.nonNullPath(path))
        return Idlefish.instance.scriptEngineService.execute(
            launch.source,
            DebugHooks.markChild(callerEngine(), createExecScriptFileExecutionConfig(launch, config)),
        )
    }

    // A debugged caller makes its child scripts debuggable too (3-Probe Debugger ROADMAP P1.7, D19); `execAutoFile` runs no
    // JavaScript. zh-CN: 被调试的调用方让其子脚本也可调试 (3-Probe Debugger ROADMAP P1.7, D19); `execAutoFile` 不运行 JavaScript.
    private fun callerEngine(): JavaScriptEngine? = if (::mScriptEngine.isInitialized) mScriptEngine else null

    fun execAutoFile(path: String, config: ExecutionConfig?): ScriptExecution {
        val resolvedPath = mScriptRuntime.files.nonNullPath(path)
        ScriptLaunchSourceFactory.enforcePythonLaunchBoundary(resolvedPath)
        return Idlefish.instance.scriptEngineService.execute(AutoFileSource(resolvedPath), config)
    }

    fun all(): NativeArray = engines.toNativeArray()

    fun stopAll(): Int = Idlefish.instance.scriptEngineService.stopAll()

    fun stopAllAndToast(): Int = Idlefish.instance.scriptEngineService.stopAllAndToast()

    companion object {

        @JvmStatic
        @VisibleForTesting
        fun createExecScriptFileExecutionConfig(
            launch: ScriptLaunchSourceFactory.Launch,
            config: ExecutionConfig?,
        ): ExecutionConfig {
            val base = config ?: ExecutionConfig()
            return launch.createExecutionConfig(
                base = base,
                overrideWorkingDirectory = base.workingDirectory.isBlank() || launch.nodeProjectLaunchSource != null,
            )
        }

        @VisibleForTesting
        @JvmStatic
        fun createExecScriptSource(name: String, script: String): JavaScriptSource {
            return if (
                JavaScriptSource.isCompilerBackedTypeScriptFileName(name) ||
                JavaScriptSource.isTypeScriptDeclarationFileName(name)
            ) {
                TypeScriptStringSource(name, script)
            } else {
                StringScriptSource(name, script)
            }
        }

        private fun execScriptInternal(name: String, script: String, config: ExecutionConfig): ScriptExecution {
            val scriptSource = createExecScriptSource(name, script).apply { prefix = "\$engine/" }
            return Idlefish.instance.scriptEngineService.execute(scriptSource, config)
        }

    }

}
