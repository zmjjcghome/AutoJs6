package com.taobao.idlefish.y.core.ui.inflater.inflaters

import android.view.ViewGroup
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.runtime.ScriptRuntime

/**
 * Created by Stardust on Nov 4, 2017.
 * Transformed by SuperMonster003 on May 20, 2023.
 */
open class ViewGroupInflater<V : ViewGroup>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : BaseViewInflater<V>(scriptRuntime, resourceParser) {

    open fun applyPendingAttributesOfChildren(view: V) {}

}