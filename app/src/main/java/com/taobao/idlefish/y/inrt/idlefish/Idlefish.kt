package com.taobao.idlefish.y.inrt.idlefish

import android.app.Application
import android.content.Context
import com.taobao.idlefish.y.inrt.LogActivity
import com.taobao.idlefish.y.inrt.SettingsActivity
import com.taobao.idlefish.y.runtime.api.AppUtils
import com.taobao.idlefish.y.Idlefish as IdlefishApp

/**
 * Created by Stardust on Apr 2, 2017.
 */
class Idlefish(application: Application) : IdlefishApp(application) {

    override fun createAppUtils(context: Context): AppUtils {
        val authorityName = "${context.packageName}.fileprovider"
        return AppUtils(context, authorityName)
    }

    override fun createRuntime() = super.createRuntime().apply {
        putProperty("class.settings", SettingsActivity::class.java)
        putProperty("class.console", LogActivity::class.java)
    }

    companion object {

        val instance
            get() = IdlefishApp.instance

    }

}
