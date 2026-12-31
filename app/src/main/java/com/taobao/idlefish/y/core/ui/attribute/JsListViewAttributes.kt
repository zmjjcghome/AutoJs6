package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsListView
import com.taobao.idlefish.y.groundwork.WrapContentLinearLayoutManager
import com.taobao.idlefish.y.runtime.ScriptRuntime

open class JsListViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : RecyclerViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsListView

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttr("orientation") { view.layoutManager = WrapContentLinearLayoutManager(view.context, LinearLayoutAttributes.ORIENTATIONS[it], false) }
    }

}