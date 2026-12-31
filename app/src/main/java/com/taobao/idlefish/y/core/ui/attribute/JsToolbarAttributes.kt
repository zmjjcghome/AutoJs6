package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsToolbar
import com.taobao.idlefish.y.runtime.ScriptRuntime

/**
 * Created by SuperMonster003 on May 20, 2023.
 */
class JsToolbarAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ToolbarAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsToolbar

}