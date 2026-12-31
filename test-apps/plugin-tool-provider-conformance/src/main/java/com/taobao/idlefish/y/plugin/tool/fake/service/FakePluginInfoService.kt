package com.taobao.idlefish.y.plugin.tool.fake.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import com.taobao.idlefish.y.plugin.common.api.IPluginInfoProvider
import com.taobao.idlefish.y.plugin.common.api.PluginInfo

/**
 * The common `com.taobao.idlefish.y.plugin.INFO` service, so that the Idlefish6 plugin center lists this test-only provider like any
 * third-party plugin and the user can authorize it there (a provider without it never appears, so it stays unauthorized).
 */
class FakePluginInfoService : Service() {

    private val binder = object : IPluginInfoProvider.Stub() {
        override fun getInfo(): PluginInfo = FakePluginToolProviderService.pluginInfo()
    }

    override fun onBind(intent: Intent?): IBinder = binder
}
