package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsSearchView
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsSearchViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : SearchViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsSearchView

}