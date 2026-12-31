package com.taobao.idlefish.y.runtime.api.modules.shizuku

import com.taobao.idlefish.y.annotation.RhinoRuntimeFunctionInterface
import com.taobao.idlefish.y.rhino.ArgumentGuards
import com.taobao.idlefish.y.rhino.ArgumentGuards.Companion.component1
import com.taobao.idlefish.y.rhino.ArgumentGuards.Companion.component2
import com.taobao.idlefish.y.rhino.extension.ScriptableExtensions.defineProp
import com.taobao.idlefish.y.runtime.ScriptRuntime
import com.taobao.idlefish.y.runtime.api.AbstractShell
import com.taobao.idlefish.y.runtime.api.WrappedShizuku
import com.taobao.idlefish.y.runtime.api.modules.app.App
import com.taobao.idlefish.y.runtime.api.modules.shell.Shell
import com.taobao.idlefish.y.runtime.api.modules.shell.ShellProcess
import com.taobao.idlefish.y.util.RhinoUtils.newNativeObject
import java.util.function.Supplier

@Suppress("unused", "UNUSED_PARAMETER")
class Shizuku(private val scriptRuntime: ScriptRuntime) : ArgumentGuards() {

    fun invoke(vararg args: Any?): AbstractShell.Result = execCommand(scriptRuntime, args)

    companion object : ArgumentGuards() {

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun execCommand(scriptRuntime: ScriptRuntime, args: Array<out Any?>): AbstractShell.Result = ensureArgumentsLengthInRange(args, 1..3) { argList ->
            scriptRuntime.shizuku.execCommand(Shell.getCommandData(argList).command)
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun getCommand(scriptRuntime: ScriptRuntime, args: Array<out Any?>): String = ensureArgumentsLengthInRange(args, 1..3) { argList ->
            Shell.getCommandData(argList).command
        }

        /**
         * `shizuku.spawn(command, options?)`: same as `shell.spawn` with `adb: true`. Options: a boolean (`root`, su
         * inside Shizuku) or `{ root?, env?, cwd? }`.
         * zh-CN: `shizuku.spawn(command, options?)`: 等同于带 `adb: true` 的 `shell.spawn`. 选项: 布尔值 (`root`, 在 Shizuku 中运行 su) 或
         * `{ root?, env?, cwd? }`.
         */
        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun spawn(scriptRuntime: ScriptRuntime, args: Array<out Any?>): ShellProcess = ensureArgumentsLengthInRange(args, 1..2) { argList ->
            val (command, options) = argList
            Shell.spawnRhino(scriptRuntime, command, options, forceAdb = true)
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun kill(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Boolean = ensureArgumentsOnlyOne(args) { app ->
            if (!WrappedShizuku.isOperational()) return@ensureArgumentsOnlyOne false
            when (val packageName = App.getPackageName(scriptRuntime, arrayOf(app))) {
                null -> false
                else -> execCommand(scriptRuntime, arrayOf("am force-stop $packageName")).code == 0
            }
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun currentPackage(scriptRuntime: ScriptRuntime, args: Array<out Any?>): String = ensureArgumentsIsEmpty(args) {
            when {
                !WrappedShizuku.isOperational() -> ""
                else -> WrappedShizuku.service?.currentPackage() ?: ""
            }
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun currentActivity(scriptRuntime: ScriptRuntime, args: Array<out Any?>): String = ensureArgumentsIsEmpty(args) {
            when {
                !WrappedShizuku.isOperational() -> ""
                else -> WrappedShizuku.service?.currentActivity() ?: ""
            }
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun currentComponent(scriptRuntime: ScriptRuntime, args: Array<out Any?>): String = ensureArgumentsIsEmpty(args) {
            when {
                !WrappedShizuku.isOperational() -> ""
                else -> WrappedShizuku.service?.currentComponent() ?: ""
            }
        }

    }

}
