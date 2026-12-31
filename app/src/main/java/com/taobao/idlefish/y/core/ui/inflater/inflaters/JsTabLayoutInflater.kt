package com.taobao.idlefish.y.core.ui.inflater.inflaters

import android.content.Context
import android.view.View
import android.view.ViewGroup
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.inflater.ViewCreator
import com.taobao.idlefish.y.core.ui.widget.JsTabLayout
import com.taobao.idlefish.y.runtime.ScriptRuntime
import com.taobao.idlefish.y.R

/**
 * Transformed by SuperMonster003 on May 20, 2023.
 */
class JsTabLayoutInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : TabLayoutInflater<JsTabLayout>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsTabLayout> = object : ViewCreator<JsTabLayout> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsTabLayout {
            return View.inflate(context, R.layout.js_tablayout, null) as JsTabLayout
        }
    }

}