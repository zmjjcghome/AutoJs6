package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsImageSwitcher
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsImageSwitcherAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ImageSwitcherAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsImageSwitcher

}