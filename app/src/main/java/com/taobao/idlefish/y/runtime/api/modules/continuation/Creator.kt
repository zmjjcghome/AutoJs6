package com.taobao.idlefish.y.runtime.api.modules.continuation

import com.taobao.idlefish.y.rhino.extension.AnyExtensions.isJsNullish
import com.taobao.idlefish.y.rhino.extension.AnyExtensions.jsBrief
import com.taobao.idlefish.y.rhino.continuation.Continuation
import com.taobao.idlefish.y.runtime.ScriptRuntime
import com.taobao.idlefish.y.util.RhinoUtils.UNDEFINED
import org.mozilla.javascript.Scriptable

class Creator(scriptRuntime: ScriptRuntime, scope: Scriptable? = null) {

    private val mContinuation = scope?.let { scriptRuntime.createContinuation(it) } ?: scriptRuntime.createContinuation()

    fun await(): Any? {
        /**
         * @Caution by SuperMonster003 on Apr 19, 2022.
         * Continuation without "continuation feature" will cause an exception
         * which makes all invocations failed and interrupted here.
         * zh-CN: 在没有 "协程特性" 的情况使用协程会造成异常, 使所有调用失败并于此处被中断.
         *
         * @example Exception snippet
         * Wrapped java.lang.IllegalStateException:
         * Cannot capture continuation from JavaScript code not called directly
         * by executeScriptWithContinuations or callFunctionWithContinuations
         *
         * @example Code for reappearance
         * engines.myEngine().hasFeature('continuation'); // false
         * Object.create(runtime.createContinuation()).suspend(); // throw error
         */
        // The script resumes at this call, not here: Continuation.resumeWith gives it its result or throws its error.
        // zh-CN: 脚本在此调用处恢复, 而不是在这里继续: Continuation.resumeWith 交回结果或抛出错误.
        return mContinuation.suspend()
    }

    fun resumeError(error: Any?) {
        require(!error.isJsNullish()) { "Argument \"error\" ${error.jsBrief()} for continuation.resumeError must be non-nullish" }
        mContinuation.resumeWith(Continuation.Result.failure(error))
    }

    @JvmOverloads
    fun resume(result: Any? = UNDEFINED) {
        mContinuation.resumeWith(Continuation.Result.success(result))
    }

}
