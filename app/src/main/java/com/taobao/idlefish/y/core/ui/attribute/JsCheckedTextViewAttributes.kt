package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsCheckedTextView
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsCheckedTextViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : CheckedTextViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsCheckedTextView

}