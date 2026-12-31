package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsRelativeLayout
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsRelativeLayoutAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : RelativeLayoutAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsRelativeLayout

}