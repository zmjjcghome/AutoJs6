package com.taobao.idlefish.y.core.ui.inflater.inflaters

import android.widget.AbsSpinner
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.runtime.ScriptRuntime

open class AbsSpinnerInflater<V : AbsSpinner>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : AdapterViewInflater<V>(scriptRuntime, resourceParser) {
    // Empty inflater.
}
