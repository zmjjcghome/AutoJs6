package com.taobao.idlefish.y.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.taobao.idlefish.y.Idlefish
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.inflater.ViewCreator
import com.taobao.idlefish.y.core.ui.widget.JsConsoleView
import com.taobao.idlefish.y.core.ui.widget.JsGlobalConsoleView
import com.taobao.idlefish.y.runtime.ScriptRuntime

/**
 * Created by SuperMonster003 on Sep 8, 2026.
 */
class JsGlobalConsoleViewInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : JsConsoleViewInflater(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsConsoleView> = object : ViewCreator<JsConsoleView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsConsoleView {
            return JsGlobalConsoleView(context).also { it.setConsole(Idlefish.instance.globalConsole) }
        }
    }

}
