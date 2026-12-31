package com.taobao.idlefish.y.core.ui.inflater.inflaters

import android.content.Context
import android.view.SurfaceView
import android.view.ViewGroup
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.inflater.ViewCreator
import com.taobao.idlefish.y.runtime.ScriptRuntime

open class SurfaceViewInflater<V : SurfaceView>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : BaseViewInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<SurfaceView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): SurfaceView {
            return SurfaceView(context)
        }
    }

}
