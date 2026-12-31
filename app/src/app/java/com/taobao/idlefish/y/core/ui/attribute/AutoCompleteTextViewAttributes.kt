package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import android.widget.AutoCompleteTextView
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.runtime.ScriptRuntime

open class AutoCompleteTextViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : EditTextAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as AutoCompleteTextView

}
