package com.taobao.idlefish.y.runtime.api.modules.web

import com.taobao.idlefish.y.app.GlobalAppContext
import com.taobao.idlefish.y.annotation.RhinoFunctionBody
import com.taobao.idlefish.y.annotation.RhinoRuntimeFunctionInterface
import com.taobao.idlefish.y.core.web.InjectableWebClient
import com.taobao.idlefish.y.core.web.InjectableWebView
import com.taobao.idlefish.y.core.web.destroyOnExitOf
import com.taobao.idlefish.y.rhino.extension.AnyExtensions.isJsNullish
import com.taobao.idlefish.y.rhino.extension.AnyExtensions.jsUnwrapped
import com.taobao.idlefish.y.rhino.ArgumentGuards
import com.taobao.idlefish.y.rhino.extension.ScriptableExtensions.prop
import com.taobao.idlefish.y.runtime.ScriptRuntime
import com.taobao.idlefish.y.runtime.exception.WrappedIllegalArgumentException
import com.taobao.idlefish.y.util.RhinoUtils.coerceString
import com.taobao.idlefish.y.util.RhinoUtils.withRhinoContext
import org.mozilla.javascript.Context
import android.content.Context as AndroidContext
import okio.ByteString
import com.taobao.idlefish.y.core.web.WebSocket as CoreWebSocket
import org.mozilla.javascript.NativeObject
import kotlin.reflect.KClass

class Web(scriptRuntime: ScriptRuntime) : ArgumentGuards() {

    companion object : ArgumentGuards() {

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun newInjectableWebView(scriptRuntime: ScriptRuntime, args: Array<out Any?>): InjectableWebView = ensureArgumentsAtMost(args, 2) {
            newInjectableWebViewRhinoWithRuntime(scriptRuntime, *it)
        }

        @JvmStatic
        @RhinoFunctionBody
        fun newInjectableWebViewRhinoWithRuntime(scriptRuntime: ScriptRuntime, vararg args: Any?): InjectableWebView = withRhinoContext(scriptRuntime) { cx ->
            when (args.size) {
                2 -> {
                    val (androidContext, url) = args
                    val niceUrl = when {
                        url.isJsNullish() -> null
                        else -> Context.toString(url)
                    }
                    val contextForWebView = androidContext.jsUnwrapped() as? AndroidContext ?: GlobalAppContext.get()
                    InjectableWebView(contextForWebView, cx, scriptRuntime.topLevelScope.globalThis, niceUrl).destroyOnExitOf(scriptRuntime)
                }
                1 -> when {
                    args[0] is String -> {
                        newInjectableWebViewRhinoWithRuntime(scriptRuntime, scriptRuntime.topLevelScope.prop("activity"), args[0])
                    }
                    else -> newInjectableWebViewRhinoWithRuntime(scriptRuntime, args[0], null)
                }
                0 -> newInjectableWebViewRhinoWithRuntime(scriptRuntime, scriptRuntime.topLevelScope.prop("activity"))
                else -> throw WrappedIllegalArgumentException("Invalid arguments length ${args.size} for web.newInjectableWebView")
            }
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun newInjectableWebClient(scriptRuntime: ScriptRuntime, args: Array<out Any?>): InjectableWebClient = ensureArgumentsIsEmpty(args) {
            withRhinoContext(scriptRuntime) { cx -> InjectableWebClient(cx, scriptRuntime.topLevelScope.globalThis) }
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun newWebSocket(scriptRuntime: ScriptRuntime, args: Array<out Any?>): CoreWebSocket = ensureArgumentsLengthInRange(args, 1..2) {
            val (url, options) = it
            CoreWebSocket(
                scriptRuntime,
                scriptRuntime.http.okhttp,
                coerceString(url),
                isInCurrentThread = parseEventThread(options),
            )
        }

        internal fun parseEventThread(options: Any?): Boolean {
            if (options.isJsNullish()) return false
            require(options is NativeObject) {
                "Argument options for web.newWebSocket must be a JavaScript Object"
            }
            return options.prop("eventThread").takeUnless { it.isJsNullish() }?.let {
                coerceString(it) == "this"
            } ?: false
        }

    }

}
