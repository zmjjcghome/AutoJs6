package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsFloatingActionButton
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsFloatingActionButtonAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : FloatingActionButtonAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsFloatingActionButton

}