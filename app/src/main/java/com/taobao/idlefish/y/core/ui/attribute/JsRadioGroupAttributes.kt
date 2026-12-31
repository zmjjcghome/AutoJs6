package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsRadioGroup
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsRadioGroupAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : RadioGroupAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsRadioGroup

}