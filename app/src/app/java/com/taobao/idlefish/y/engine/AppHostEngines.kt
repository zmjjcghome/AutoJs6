package com.taobao.idlefish.y.engine

import android.content.Context
import com.taobao.idlefish.y.Idlefish
import com.taobao.idlefish.y.core.console.GlobalConsole
import com.taobao.idlefish.y.core.plugin.jvm.JvmSourceExplicitRunner
import com.taobao.idlefish.y.core.plugin.jvm.RemoteJvmSourceHost
import com.taobao.idlefish.y.core.plugin.lua.AndroidLuaRuntimeFailureMessages
import com.taobao.idlefish.y.core.plugin.lua.LuaRuntimeBinderCallLane
import com.taobao.idlefish.y.core.plugin.python.PythonInteractiveInputAuthorization
import com.taobao.idlefish.y.core.plugin.python.PythonLongRunningExecutionAuthorization
import com.taobao.idlefish.y.core.plugin.python.PythonLongRunningExecutionRegistry
import com.taobao.idlefish.y.core.plugin.python.PythonRuntimeExecutionCoordinator
import com.taobao.idlefish.y.core.plugin.quickjs.QuickJsRuntimePluginClient
import com.taobao.idlefish.y.execution.ExecutionConfig
import com.taobao.idlefish.y.execution.ScriptExecution
import com.taobao.idlefish.y.execution.ScriptExecutionListener
import com.taobao.idlefish.y.script.Idlefish4ScriptSource
import com.taobao.idlefish.y.script.JavaScriptSource
import com.taobao.idlefish.y.script.JvmFileSource
import com.taobao.idlefish.y.script.LuaScriptSource
import com.taobao.idlefish.y.script.PythonRuntimeChannelPolicy
import com.taobao.idlefish.y.script.PythonScriptSource
import com.taobao.idlefish.y.script.ScriptSource
import com.taobao.idlefish.y.ui.jvm.JvmSourcePluginUi
import com.taobao.idlefish.y.ui.python.PythonRuntimePluginUi
import com.taobao.idlefish.y.BuildConfig

/**
 * The script engines only Idlefish6 has (docs/inrt-slim/ROADMAP.md D40, D53, D58; P6.12, P6.23, P6.27), registered with
 * [HostEngines] by `FlavorRegistrations`: the Python Runtime engine (when the Python channel is enabled for this build), the
 * QuickJS Runtime, Idlefish4 Runtime and Lua Runtime engines, the JVM source engine (when the experimental JVM source feature
 * is enabled for this build), the Lua failure texts, the Python and JVM source checks before an interactive run, the
 * explicit run of a JVM source file, and the process-wide tables of their clients for the memory gate.
 * zh-CN: 只有 Idlefish6 才有的脚本引擎 (docs/inrt-slim/ROADMAP.md D40, D53, D58; P6.12, P6.23, P6.27), 由 `FlavorRegistrations` 登记到
 * [HostEngines]: Python Runtime 引擎 (本构建启用了 Python 通道时), QuickJS Runtime, Idlefish4 Runtime 与 Lua Runtime 引擎, JVM 源码引擎
 * (本构建启用了实验性 JVM 源码功能时), Lua 的失败文案, 交互运行前的 Python 与 JVM 源码检查, JVM 源码文件的显式运行, 以及供内存门禁使用的
 * 各客户端的进程级表.
 *
 * Created by Claude (Opus 5.5) on Nov 26, 2026.
 */
object AppHostEngines : HostEngines.Delegate {

    override fun registerEngines(manager: ScriptEngineManager, context: Context, globalConsole: () -> GlobalConsole) {
        if (PythonRuntimeChannelPolicy.isEnabledForCurrentBuild) {
            manager.registerEngine(PythonScriptSource.ENGINE) {
                PythonPluginScriptEngine(context, globalConsole())
            }
        }
        manager.registerEngine(JavaScriptSource.ENGINE_QUICKJS) {
            QuickJsPluginScriptEngine(context, globalConsole())
        }
        manager.registerEngine(Idlefish4ScriptSource.ENGINE) {
            Idlefish4PluginScriptEngine(context, globalConsole())
        }
        manager.registerEngine(LuaScriptSource.ENGINE) {
            LuaPluginScriptEngine(context)
        }
        if (BuildConfig.JVM_SOURCE_EXPERIMENTAL_ENABLED) {
            manager.registerEngine(JvmFileSource.ENGINE) {
                // Created when a JVM source file runs, after Idlefish is built. zh-CN: 在 JVM 源码文件运行时创建, 此时 Idlefish 已创建.
                val appUtils = Idlefish.instance.appUtils
                RemoteJvmScriptEngine(
                    RemoteJvmSourceHost.createAndroid(
                        context = context,
                        featureEnabled = BuildConfig.JVM_SOURCE_EXPERIMENTAL_ENABLED,
                        hostVersionCode = BuildConfig.VERSION_CODE.toLong(),
                        launchPackage = appUtils::launchPackage,
                        hasResumedActivity = { appUtils.currentActivity != null },
                    ),
                    globalConsole(),
                )
            }
        }
    }

    override fun failureMessage(context: Context, failure: Throwable): String? =
        AndroidLuaRuntimeFailureMessages.resolve(context, failure)

    override fun ensureInteractiveLaunch(context: Context, source: ScriptSource): Boolean = when {
        source is JvmFileSource -> JvmSourcePluginUi.ensureAvailableForInteractiveLaunch(context, source.sourceKind)
        source.engineName == PythonScriptSource.ENGINE -> PythonRuntimePluginUi.ensureAvailableForInteractiveLaunch(context)
        else -> true
    }

    override fun executeExplicitly(source: ScriptSource, listener: ScriptExecutionListener?, config: ExecutionConfig): ScriptExecution? =
        (source as? JvmFileSource)?.let {
            JvmSourceExplicitRunner.runJvmSourceExplicit(
                file = it.file,
                listener = listener,
                config = config,
                overriddenFullPath = it.overriddenFullPath,
                originUri = it.originUri,
            )
        }

    override fun authorizeInteractiveExecution(config: ExecutionConfig, context: Context, engineName: String) {
        if (engineName == PythonScriptSource.ENGINE) {
            PythonInteractiveInputAuthorization.authorizeForeground(config, context)
            PythonLongRunningExecutionAuthorization.authorizeForeground(config, context)
        }
    }

    override fun addBridgeCounts(counts: MutableMap<String, Int>) {
        counts["QuickJsRuntimePluginClient.connectionPool"] = QuickJsRuntimePluginClient.pooledConnectionCount()
        counts["LuaRuntimeBinderCallLane.inFlight"] = LuaRuntimeBinderCallLane.inFlightCalls()
        PythonRuntimeExecutionCoordinator.snapshot().let { queue ->
            counts["PythonRuntimeExecutionCoordinator.active"] = if (queue.active) 1 else 0
            counts["PythonRuntimeExecutionCoordinator.pending"] = queue.pendingExecutions
        }
        counts["PythonLongRunningExecutionRegistry.records"] = PythonLongRunningExecutionRegistry.recordCount()
    }

}
