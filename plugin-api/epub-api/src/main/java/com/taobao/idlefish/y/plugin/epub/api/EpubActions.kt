package com.taobao.idlefish.y.plugin.epub.api

import com.taobao.idlefish.y.plugin.common.api.PluginActions

/**
 * Discovery and launch contract of the EPUB plugin family. The literals are frozen: the plugin
 * manifest, the host `<queries>` block, the plugin center registration and the reader launcher
 * all repeat them.
 */
object EpubActions {

    /** Generic plugin-discovery action answered by the plugin's `IPluginInfoProvider` service. */
    const val INFO = PluginActions.INFO

    /** Action of the [IEpubPlugin] service; always paired with [SERVICE_CATEGORY]. */
    const val SERVICE_ACTION = "com.taobao.idlefish.y.plugin.EPUB"

    /** Intent category of the EPUB service, so unrelated `com.taobao.idlefish.y.plugin.*` services never match. */
    const val SERVICE_CATEGORY = "epub"

    /** Signature permission every Binder entry point and the reader entry of the plugin require. */
    const val PLUGIN_PERMISSION = "com.taobao.idlefish.y.permission.PLUGIN"

    /** Separate entry for independently signed applications carrying the Idlefish6 runtime. */
    const val PACKAGED_SERVICE_ACTION = "com.taobao.idlefish.y.plugin.EPUB_PACKAGED"
    const val PACKAGED_PERMISSION = "com.taobao.idlefish.y.plugin.epub.permission.RUNTIME"
    const val PACKAGED_READER_ACTIVITY_ACTION = "com.taobao.idlefish.y.plugin.EPUB_PACKAGED_READER_OPEN"

    /**
     * Action of the plugin reader Activity that claims a session opened by [IEpubPlugin.openReader].
     * The host starts it with an explicit component and [EXTRA_SESSION_TOKEN] as the only extra;
     * the plugin never starts the Activity from its service (two-step launch, roadmap D12).
     */
    const val READER_ACTIVITY_ACTION = "com.taobao.idlefish.y.plugin.EPUB_READER_OPEN"

    /** String extra of [READER_ACTIVITY_ACTION]: the session token from `IEpubReaderSession.getState`. */
    const val EXTRA_SESSION_TOKEN = "com.taobao.idlefish.y.plugin.epub.extra.SESSION_TOKEN"
}
