package com.taobao.idlefish.y.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatSpinner
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.inflater.ViewCreator
import com.taobao.idlefish.y.runtime.ScriptRuntime

open class AppCompatSpinnerInflater<V : AppCompatSpinner>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : SpinnerInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<AppCompatSpinner> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): AppCompatSpinner {
            return AppCompatSpinner(context)
        }
    }

}
