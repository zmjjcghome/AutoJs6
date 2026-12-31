package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsDatePicker
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsDatePickerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : DatePickerAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsDatePicker

}