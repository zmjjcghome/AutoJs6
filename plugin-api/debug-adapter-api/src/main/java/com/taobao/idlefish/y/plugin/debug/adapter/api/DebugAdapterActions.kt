package com.taobao.idlefish.y.plugin.debug.adapter.api

import com.taobao.idlefish.y.plugin.common.api.PluginActions

/**
 * Discovery contract of the debug adapter plugin family (roadmap T1). The literals are frozen: the
 * plugin manifest, the host `<queries>` block, and the plugin center registration all repeat them.
 */
object DebugAdapterActions {

    /** Generic plugin-discovery action answered by the plugin's `IPluginInfoProvider` service. */
    const val INFO = PluginActions.INFO

    /** Action of the [IDebugAdapterPlugin] service; always paired with [SERVICE_CATEGORY]. */
    const val SERVICE_ACTION = "com.taobao.idlefish.y.plugin.DEBUG_ADAPTER"

    /** Intent category of the plugin service, so unrelated `com.taobao.idlefish.y.plugin.*` services never match. */
    const val SERVICE_CATEGORY = "debug-adapter"

    /** Signature permission every Binder entry point of the plugin requires from its caller. */
    const val PLUGIN_PERMISSION = "com.taobao.idlefish.y.permission.PLUGIN"

    /** Parameterless settings entry, exported only behind [PLUGIN_PERMISSION]. */
    const val OPEN_SETTINGS = "com.taobao.idlefish.y.plugin.debug.adapter.action.OPEN_SETTINGS"
}
