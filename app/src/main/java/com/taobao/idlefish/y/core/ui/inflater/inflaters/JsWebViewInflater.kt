package com.taobao.idlefish.y.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.inflater.ViewCreator
import com.taobao.idlefish.y.core.ui.widget.JsWebView
import com.taobao.idlefish.y.runtime.ScriptRuntime

/**
 * Created by SuperMonster003 on May 15, 2023.
 * Transformed by SuperMonster003 on May 20, 2023.
 */
class JsWebViewInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : WebViewInflater<JsWebView>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsWebView> = object : ViewCreator<JsWebView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsWebView {
            return JsWebView(context)
        }
    }

}