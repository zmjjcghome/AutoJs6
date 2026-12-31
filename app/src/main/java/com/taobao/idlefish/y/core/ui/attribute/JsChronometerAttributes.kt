package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsChronometer
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsChronometerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ChronometerAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsChronometer

}