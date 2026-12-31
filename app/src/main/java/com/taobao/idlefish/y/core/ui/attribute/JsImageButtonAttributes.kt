package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsImageButton
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsImageButtonAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ImageButtonAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsImageButton

}