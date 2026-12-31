package com.taobao.idlefish.y.core.ui.inflater.inflaters

import android.content.Context
import android.view.View
import android.view.ViewGroup
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.inflater.ViewCreator
import com.taobao.idlefish.y.core.ui.widget.JsAppBarLayout
import com.taobao.idlefish.y.runtime.ScriptRuntime
import com.taobao.idlefish.y.R

class JsAppBarLayoutInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : AppBarLayoutInflater<JsAppBarLayout>(scriptRuntime, resourceParser) {

    override fun getCreator() = object : ViewCreator<JsAppBarLayout> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsAppBarLayout {
            return View.inflate(context, R.layout.js_appbar, null) as JsAppBarLayout
        }
    }

}