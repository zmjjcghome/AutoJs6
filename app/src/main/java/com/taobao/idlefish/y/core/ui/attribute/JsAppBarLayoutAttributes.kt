package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.widget.JsAppBarLayout
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsAppBarLayoutAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : AppBarLayoutAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsAppBarLayout

}