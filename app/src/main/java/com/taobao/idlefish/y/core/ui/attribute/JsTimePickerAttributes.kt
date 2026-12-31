package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsTimePicker
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsTimePickerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : TimePickerAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsTimePicker

}