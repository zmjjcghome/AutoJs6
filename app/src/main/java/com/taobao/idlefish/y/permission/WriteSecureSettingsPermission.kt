package com.taobao.idlefish.y.permission

import android.content.Context
import com.taobao.idlefish.y.ui.main.drawer.CommandBasedPermissionItemHelper
import com.taobao.idlefish.y.ui.main.drawer.IPermissionItem.Companion.ACTION
import com.taobao.idlefish.y.util.SettingsUtils

class WriteSecureSettingsPermission(override val context: Context) : CommandBasedPermissionItemHelper {

    override fun has(): Boolean = SettingsUtils.SecureSettings.isGranted(context)

    override fun getCommand(action: ACTION): String {
        val actionString = when (action) {
            ACTION.REQUEST -> "grant"
            ACTION.REVOKE -> "revoke"
        }
        return "pm $actionString ${context.packageName} ${Base.WRITE_SECURE_SETTINGS_PERMISSION}"
    }

}