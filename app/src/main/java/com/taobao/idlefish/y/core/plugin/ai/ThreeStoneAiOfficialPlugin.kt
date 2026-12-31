package com.taobao.idlefish.y.core.plugin.ai

/**
 * Stable identity of 3-Stone AI, the official AI plugin.
 *
 * Scripts use this plugin and its declared default target when no selector is provided. An
 * explicit `plugin` selector may still override the provider or choose another exact component.
 */
internal object ThreeStoneAiOfficialPlugin {
    const val DISPLAY_NAME = "3-Stone AI"
    const val PACKAGE_NAME = "io.github.supermonster003.idlefish6.plugin.threestoneai"
    const val CLASS_NAME = "$PACKAGE_NAME.provider.ThreeStoneAiProviderService"
    const val RUNTIME_CLASS_NAME = "$PACKAGE_NAME.provider.ThreeStoneAiRuntimeService"
    const val ACCESS_AUTHORITY = "$PACKAGE_NAME.runtime-access"
    const val ACCESS_ACTIVITY = "$PACKAGE_NAME.provider.RuntimeAccessActivity"
    const val RUNTIME_PERMISSION = "com.taobao.idlefish.y.permission.AI_RUNTIME"
    fun acceptsPermission(component: AiProviderComponent, permission: String?): Boolean =
        permission == com.taobao.idlefish.y.plugin.ai.provider.api.AiProviderProtocol.PLUGIN_PERMISSION ||
            component.packageName == PACKAGE_NAME && component.className == RUNTIME_CLASS_NAME && permission == RUNTIME_PERMISSION
    const val PROVIDER_ID = "idlefish6.three-stone-ai"
}
