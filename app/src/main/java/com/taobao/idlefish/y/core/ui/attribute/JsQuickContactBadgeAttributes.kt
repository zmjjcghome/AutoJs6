package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsQuickContactBadge
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsQuickContactBadgeAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : QuickContactBadgeAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsQuickContactBadge

}