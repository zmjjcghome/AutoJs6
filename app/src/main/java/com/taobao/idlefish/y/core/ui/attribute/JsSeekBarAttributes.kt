package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsSeekBar
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsSeekBarAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : SeekBarAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsSeekBar

}
