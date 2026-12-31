package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsCheckBox
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsCheckBoxAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : AppCompatCheckBoxAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsCheckBox

}