package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsSwitch
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsSwitchAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : SwitchCompatAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsSwitch

}