package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import android.widget.AbsSpinner
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.runtime.ScriptRuntime

open class AbsSpinnerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : AdapterViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as AbsSpinner

}
