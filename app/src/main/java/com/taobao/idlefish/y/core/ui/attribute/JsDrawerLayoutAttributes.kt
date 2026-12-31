package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsDrawerLayout
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsDrawerLayoutAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : DrawerLayoutAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsDrawerLayout

}