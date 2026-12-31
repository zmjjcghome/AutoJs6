package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import androidx.drawerlayout.widget.DrawerLayout
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.runtime.ScriptRuntime

open class DrawerLayoutAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ViewGroupAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as DrawerLayout

}
