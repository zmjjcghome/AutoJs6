package com.taobao.idlefish.y.core.ui.attribute

import android.view.View
import android.widget.VideoView
import com.taobao.idlefish.y.core.ui.inflater.ResourceParser
import com.taobao.idlefish.y.core.ui.inflater.util.Strings
import com.taobao.idlefish.y.runtime.ScriptRuntime

open class VideoViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : SurfaceViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as VideoView

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttrs(arrayOf("videoPath", "path", "src")) { view.setVideoPath(Strings.parsePath(view, it) ?: return@registerAttrs) }
    }

}
