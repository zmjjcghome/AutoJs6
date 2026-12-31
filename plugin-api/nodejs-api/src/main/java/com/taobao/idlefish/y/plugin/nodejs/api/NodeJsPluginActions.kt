package com.taobao.idlefish.y.plugin.nodejs.api

object NodeJsPluginActions {
    /** Frozen generic plugin-discovery action; Android manifests use the same literal. */
    const val INFO = "com.taobao.idlefish.y.plugin.INFO"
    const val RUNTIME = "com.taobao.idlefish.y.plugin.nodejs.RUNTIME"
    /** External runtime access for independently signed packaged applications. */
    const val PACKAGED_RUNTIME = "com.taobao.idlefish.y.plugin.nodejs.PACKAGED_RUNTIME"
    const val PACKAGED_WAKE = "com.taobao.idlefish.y.plugin.nodejs.PACKAGED_WAKE"
    const val PACKAGED_RUNTIME_PERMISSION = "com.taobao.idlefish.y.plugin.nodejs.permission.RUNTIME"
}
