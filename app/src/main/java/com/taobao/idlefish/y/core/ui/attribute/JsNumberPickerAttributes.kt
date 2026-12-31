package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsNumberPicker
import com.taobao.idlefish.y.runtime.ScriptRuntime

open class JsNumberPickerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : NumberPickerAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsNumberPicker

}