package com.taobao.idlefish.y.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatTextView
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.inflater.ViewCreator
import com.taobao.idlefish.y.core.ui.widget.JsTextView
import com.taobao.idlefish.y.runtime.ScriptRuntime

class JsTextViewInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : AppCompatTextViewInflater<JsTextView>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in AppCompatTextView> = object : ViewCreator<AppCompatTextView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsTextView {
            return JsTextView(context)
        }
    }

}