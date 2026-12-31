package com.taobao.idlefish.y.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.inflater.ViewCreator
import com.taobao.idlefish.y.core.ui.widget.JsImageSwitcher
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsImageSwitcherInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ImageSwitcherInflater<JsImageSwitcher>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<JsImageSwitcher> = object : ViewCreator<JsImageSwitcher> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsImageSwitcher {
            return JsImageSwitcher(context)
        }
    }

}