package com.taobao.idlefish.y.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import android.widget.ViewAnimator
import android.widget.ViewSwitcher
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.inflater.ViewCreator
import com.taobao.idlefish.y.runtime.ScriptRuntime

open class ViewSwitcherInflater<V : ViewAnimator>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ViewAnimatorInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<ViewAnimator> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): ViewSwitcher {
            return ViewSwitcher(context)
        }
    }

}
