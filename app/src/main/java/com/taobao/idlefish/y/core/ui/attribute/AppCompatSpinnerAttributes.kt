package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import androidx.appcompat.widget.AppCompatSpinner
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.runtime.ScriptRuntime

open class AppCompatSpinnerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : SpinnerAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as AppCompatSpinner

}
