package com.taobao.idlefish.y.apkbuilder.template

import com.taobao.idlefish.y.core.plugin.center.PluginAbiUtils

internal object ApkBuilderTemplateAbiPolicy {

    fun isCompatible(
        supportedAbis: Collection<String>?,
        deviceAbis: Collection<String>,
    ): Boolean {
        return !PluginAbiUtils.hasMismatchWithDevice(supportedAbis, deviceAbis)
    }
}
