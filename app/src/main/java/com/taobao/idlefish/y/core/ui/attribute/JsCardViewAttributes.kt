package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsCardView
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsCardViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : CardViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsCardView

}