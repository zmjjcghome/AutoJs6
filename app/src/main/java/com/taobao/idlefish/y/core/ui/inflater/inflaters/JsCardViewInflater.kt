package com.taobao.idlefish.y.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.inflater.ViewCreator
import com.taobao.idlefish.y.core.ui.widget.JsCardView
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsCardViewInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : CardViewInflater<JsCardView>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsCardView> = object : ViewCreator<JsCardView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsCardView {
            return JsCardView(context)
        }
    }

}