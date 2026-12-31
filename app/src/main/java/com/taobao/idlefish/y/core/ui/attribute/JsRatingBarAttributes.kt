package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsRatingBar
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsRatingBarAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : RatingBarAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsRatingBar

}