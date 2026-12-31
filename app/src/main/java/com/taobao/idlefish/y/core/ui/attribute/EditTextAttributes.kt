package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import android.widget.EditText
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.runtime.ScriptRuntime

open class EditTextAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : TextViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as EditText

}
