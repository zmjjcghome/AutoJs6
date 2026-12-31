package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsCalendarView
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsCalendarViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : CalendarViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsCalendarView

}