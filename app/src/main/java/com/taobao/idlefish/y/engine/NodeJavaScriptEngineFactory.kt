package com.taobao.idlefish.y.engine

import android.content.Context

object NodeJavaScriptEngineFactory {
    fun create(context: Context): JavaScriptEngine = NodePluginJavaScriptEngine(context)
}
