package com.taobao.idlefish.y.engine

import android.view.accessibility.AccessibilityWindowInfo
import com.taobao.idlefish.y.Idlefish
import com.taobao.idlefish.y.core.accessibility.node.NodeLifecycle
import com.taobao.idlefish.y.core.accessibility.node.default
import com.taobao.idlefish.y.core.accessibility.node.release
import com.taobao.idlefish.y.core.accessibility.window.A11yWindowRootPolicy
import com.taobao.idlefish.y.core.accessibility.window.WindowRootProvider
import com.taobao.idlefish.y.core.activity.ActivityWindowIdentity

/** A newly bound service need not replay the Activity's earlier window event. */
internal object RuntimeFlowForeground {
    fun read(): ActivityWindowIdentity {
        val idlefish = Idlefish.instance
        val recorded = idlefish.infoProvider.accessibilityIdentity
        val provider = WindowRootProvider.default
        val root = provider.currentRoot(A11yWindowRootPolicy(filter = {
            it.type == AccessibilityWindowInfo.TYPE_APPLICATION && it.isFocused
        })) ?: provider.activeRoot(A11yWindowRootPolicy())
        val windowPackage = try { root?.packageName?.toString() } finally { NodeLifecycle.default.release(root) }
        val activity = idlefish.appUtils.currentActivity?.takeIf { !it.isFinishing && it.hasWindowFocus() }
        val owned = activity?.componentName?.let { ActivityWindowIdentity(it.packageName, it.className) }
        return recorded.foreground(windowPackage, owned)
    }
}
