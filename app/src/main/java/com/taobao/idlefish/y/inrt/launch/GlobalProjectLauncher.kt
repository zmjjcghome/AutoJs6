package com.taobao.idlefish.y.inrt.launch

import android.annotation.SuppressLint
import com.taobao.idlefish.y.app.GlobalAppContext

/**
 * Created by Stardust on Mar 21, 2018.
 */
@SuppressLint("StaticFieldLeak")
object GlobalProjectLauncher: AssetsProjectLauncher("project", GlobalAppContext.get())
