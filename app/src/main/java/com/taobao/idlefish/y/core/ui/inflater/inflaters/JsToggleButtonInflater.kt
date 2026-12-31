package com.taobao.idlefish.y.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.inflater.ViewCreator
import com.taobao.idlefish.y.core.ui.widget.JsToggleButton
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsToggleButtonInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ToggleButtonInflater<JsToggleButton>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsToggleButton> = object : ViewCreator<JsToggleButton> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsToggleButton {
            return JsToggleButton(context)
        }
    }

}