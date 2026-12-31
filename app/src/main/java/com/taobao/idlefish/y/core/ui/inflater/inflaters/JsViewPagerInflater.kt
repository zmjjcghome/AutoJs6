package com.taobao.idlefish.y.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.inflater.ViewCreator
import com.taobao.idlefish.y.core.ui.widget.JsViewPager
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsViewPagerInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ViewPagerInflater<JsViewPager>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsViewPager> = object : ViewCreator<JsViewPager> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsViewPager {
            return JsViewPager(context)
        }
    }

}