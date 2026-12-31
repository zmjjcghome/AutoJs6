package com.taobao.idlefish.y.service

import android.content.Context
import android.content.Intent
import android.provider.Settings
import com.taobao.idlefish.y.core.notification.NotificationListenerService
import com.taobao.idlefish.y.ui.main.drawer.ServiceItemHelper
import com.taobao.idlefish.y.util.IntentUtils.startSafely

class NotificationService(override val context: Context) : ServiceItemHelper {

    override val isRunning: Boolean
        get() = NotificationListenerService.isNotificationListenerEnabled(context)

    override fun start(): Boolean = false.also { config() }

    override fun stop(): Boolean = false.also { config() }

    fun config() {
        Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS).startSafely(context)
    }

}