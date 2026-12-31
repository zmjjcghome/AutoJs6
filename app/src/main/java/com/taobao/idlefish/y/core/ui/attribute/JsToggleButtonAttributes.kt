package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsToggleButton
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsToggleButtonAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ToggleButtonAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsToggleButton

}