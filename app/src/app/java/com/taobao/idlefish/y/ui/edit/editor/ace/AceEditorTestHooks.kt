package com.taobao.idlefish.y.ui.edit.editor.ace

import com.taobao.idlefish.y.BuildConfig

object AceEditorTestHooks {

    @Volatile
    var forceLargeFileNativeRoute: Boolean = false

    fun shouldForceLargeFileNativeRoute(): Boolean = BuildConfig.DEBUG && forceLargeFileNativeRoute
}
