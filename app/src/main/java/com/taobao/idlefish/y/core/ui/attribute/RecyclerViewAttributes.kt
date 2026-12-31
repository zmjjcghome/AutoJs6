package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.runtime.ScriptRuntime

open class RecyclerViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ViewGroupAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as RecyclerView

}
