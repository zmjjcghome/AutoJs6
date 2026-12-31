package com.taobao.idlefish.y.runtime.api.modules

import com.taobao.idlefish.y.runtime.ScriptRuntime
import com.taobao.idlefish.y.runtime.api.ScriptPromiseAdapter
import com.taobao.idlefish.y.util.RhinoUtils.callFunction

internal fun ScriptPromiseAdapter.toJsPromise(scriptRuntime: ScriptRuntime): Any {
    return requireNotNull(
        callFunction(
            scriptRuntime,
            scriptRuntime.js_ResultAdapter,
            "promise",
            arrayOf(this),
        ),
    )
}
