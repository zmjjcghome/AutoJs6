package com.taobao.idlefish.y.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.inflater.ViewCreator
import com.taobao.idlefish.y.core.ui.widget.JsViewSwitcher
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsViewSwitcherInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ViewSwitcherInflater<JsViewSwitcher>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsViewSwitcher> = object : ViewCreator<JsViewSwitcher> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsViewSwitcher {
            return JsViewSwitcher(context)
        }
    }

}