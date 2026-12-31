package com.taobao.idlefish.y.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.inflater.ViewCreator
import com.taobao.idlefish.y.core.ui.widget.JsViewFlipper
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsViewFlipperInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ViewFlipperInflater<JsViewFlipper>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsViewFlipper> = object : ViewCreator<JsViewFlipper> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsViewFlipper {
            return JsViewFlipper(context)
        }
    }

}