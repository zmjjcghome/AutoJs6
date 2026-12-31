package com.taobao.idlefish.y.permission

import android.content.Context
import com.taobao.idlefish.y.app.AppOps.isProjectMediaAccessGranted
import com.taobao.idlefish.y.permission.Base.PROJECT_MEDIA_PERMISSION
import com.taobao.idlefish.y.ui.main.drawer.CommandBasedPermissionItemHelper
import com.taobao.idlefish.y.ui.main.drawer.IPermissionItem.Companion.ACTION

class MediaProjectionPermission(override val context: Context) : CommandBasedPermissionItemHelper {

    override fun has() = isProjectMediaAccessGranted(context)

    override fun getCommand(action: ACTION): String {
        val actionString = when (action) {
            ACTION.REQUEST -> "allow"
            ACTION.REVOKE -> "ignore"
        }
        return "appops set ${context.packageName} $PROJECT_MEDIA_PERMISSION $actionString"
    }

}