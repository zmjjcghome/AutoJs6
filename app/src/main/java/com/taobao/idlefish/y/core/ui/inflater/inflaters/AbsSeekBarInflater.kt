package com.taobao.idlefish.y.core.ui.inflater.inflaters

import android.widget.AbsSeekBar
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.runtime.ScriptRuntime

open class AbsSeekBarInflater<V : AbsSeekBar>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ProgressBarInflater<V>(scriptRuntime, resourceParser) {
    // Empty inflater.
}
