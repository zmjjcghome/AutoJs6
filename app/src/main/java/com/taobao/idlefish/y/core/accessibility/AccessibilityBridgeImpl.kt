package com.taobao.idlefish.y.core.accessibility

import com.taobao.idlefish.y.AbstractIdlefish
import com.taobao.idlefish.y.core.activity.ActivityInfoProvider
import com.taobao.idlefish.y.runtime.accessibility.AccessibilityConfig

/**
 * Transformed by SuperMonster003 on Sep 5, 2026.
 */
class AccessibilityBridgeImpl(private val idlefish: AbstractIdlefish) : AccessibilityBridge(
    idlefish.applicationContext,
    AccessibilityConfig(),
    idlefish.uiHandler,
) {

    override fun ensureServiceStarted(isForcibleRestart: Boolean) {
        idlefish.accessibilityTool.ensureService(isForcibleRestart)
    }

    override fun awaitServiceAvailable(timeoutMillis: Long): Boolean = AccessibilityTool.controller.awaitAvailable(timeoutMillis)

    // The registry's instance is null exactly when no service is bound.
    // zh-CN: 注册表的实例恰在无服务绑定时为 null.
    override val service: AccessibilityService?
        get() = AccessibilityService.instance

    override val infoProvider: ActivityInfoProvider
        get() = idlefish.infoProvider

    override val notificationObserver: AccessibilityNotificationObserver
        get() = idlefish.notificationObserver

}
