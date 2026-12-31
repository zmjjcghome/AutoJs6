package com.taobao.idlefish.y.permission

import android.content.Context
import com.taobao.idlefish.y.app.AppOps.isUsageStatsPermissionGranted
import com.taobao.idlefish.y.ui.main.drawer.PermissionItemHelper
import com.taobao.idlefish.y.util.IntentUtils

class UsageStatsPermission(override val context: Context) : PermissionItemHelper {

    override fun has() = isUsageStatsPermissionGranted(context)

    override fun request() = false.also { config() }

    override fun revoke() = false.also { config() }

    fun config() = IntentUtils.requestAppUsagePermission(context)

}