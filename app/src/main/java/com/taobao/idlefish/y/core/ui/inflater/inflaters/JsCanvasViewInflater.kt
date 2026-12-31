package com.taobao.idlefish.y.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.taobao.idlefish.y.core.ui.widget.JsCanvasView
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.inflater.ViewCreator
import com.taobao.idlefish.y.runtime.ScriptRuntime

/**
 * Created by Stardust on Mar 16, 2018.
 */
class JsCanvasViewInflater(private val scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : TextureViewInflater<JsCanvasView>(scriptRuntime, resourceParser) {

    override fun getCreator() = object : ViewCreator<JsCanvasView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsCanvasView {
            return JsCanvasView(context).apply { initWithScriptRuntime(scriptRuntime) }
        }
    }

}