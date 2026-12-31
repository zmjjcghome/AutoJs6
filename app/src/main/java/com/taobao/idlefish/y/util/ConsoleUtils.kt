package com.taobao.idlefish.y.util

import android.content.Context
import com.taobao.idlefish.y.app.GlobalAppContext
import com.taobao.idlefish.y.HostUi

object ConsoleUtils {

    @JvmStatic
    @JvmOverloads
    fun launch(context: Context? = GlobalAppContext.get()) = try {
        context?.let { HostUi.delegate.openLog(it) }
        true
    } catch (e: Exception) {
        e.printStackTrace()
        false
    }

}