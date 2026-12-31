package com.taobao.idlefish.y.runtime.api.modules.automator

import com.taobao.idlefish.y.rhino.ArgumentGuards
import com.taobao.idlefish.y.runtime.ScriptRuntime
import com.taobao.idlefish.y.runtime.api.WrappedShizuku
import com.taobao.idlefish.y.runtime.exception.WrappedIllegalArgumentException
import com.taobao.idlefish.y.util.RootUtils
import org.mozilla.javascript.Scriptable

@Suppress("unused")
class RootAutomator(private val scriptRuntime: ScriptRuntime) : ArgumentGuards() {

    fun construct(vararg args: Any?): Scriptable = ensureArgumentsAtMost(args, 1) {
        if (!RootUtils.isRootAvailable() && !WrappedShizuku.isOperational()) {
            throw RuntimeException("RootAutomator must be instantiated with root access or shizuku access")
        }
        when (it.size) {
            0 -> RootAutomatorNativeObject(scriptRuntime)
            1 -> RootAutomatorNativeObject(scriptRuntime, it[0])
            else -> throw WrappedIllegalArgumentException("Invalid arguments length ${it.size} for RootAutomator constructor")
        }
    }

}
