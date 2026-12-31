package com.taobao.idlefish.y.core.plugin.idlefish4

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.Bundle
import android.os.IBinder
import androidx.core.content.pm.PackageInfoCompat
import com.taobao.idlefish.y.core.plugin.AidlPluginHost
import com.taobao.idlefish.y.core.plugin.center.PluginEnableStore
import com.taobao.idlefish.y.core.plugin.center.PluginTrustManager
import com.taobao.idlefish.y.plugin.idlefish4.runtime.api.Idlefish4PluginActions
import com.taobao.idlefish.y.plugin.idlefish4.runtime.api.Idlefish4PluginCapabilityKeys
import com.taobao.idlefish.y.plugin.idlefish4.runtime.api.Idlefish4PluginIds
import com.taobao.idlefish.y.plugin.idlefish4.runtime.api.Idlefish4RuntimeContract
import com.taobao.idlefish.y.plugin.idlefish4.runtime.api.IIdlefish4RuntimeCallback
import com.taobao.idlefish.y.plugin.idlefish4.runtime.api.IIdlefish4RuntimePlugin

/**
 * Discovery, trust and Binder access for the Idlefish4 Runtime plugin (protocol V1). The plugin
 * identity is pinned at selection time and re-checked before every call, like the QuickJS client.
 *
 * zh-CN: Idlefish4 Runtime 插件 (协议 V1) 的发现, 信任与 Binder 访问. 选择时固定插件身份, 每次调用前
 * 重新校验, 与 QuickJS 客户端同构.
 */
internal object Idlefish4RuntimePluginClient {
    private val host = AidlPluginHost(
        action = Idlefish4PluginActions.RUNTIME,
        category = Idlefish4PluginActions.CATEGORY,
        tag = "Idlefish4RuntimePluginClient",
        moduleLabel = "Idlefish4 Runtime",
        proxyFactory = IIdlefish4RuntimePlugin.Stub::asInterface,
        infoReader = { runtime ->
            val descriptor = runtime.asBinder().interfaceDescriptor
            check(descriptor == Idlefish4RuntimeContract.BINDER_DESCRIPTOR) {
                "Unexpected Idlefish4 runtime Binder descriptor: $descriptor"
            }
            runtime.info
        },
        preBindValidator = ::validateServiceForNewCall,
    )

    internal class Selection internal constructor(
        internal val discovered: AidlPluginHost.Discovered,
        internal val identity: ProviderIdentity,
    ) {
        val providerUid: Int
            get() = identity.uid

        val idlefish4VersionName: String?
            get() = discovered.pluginInfo?.capabilities?.getString(Idlefish4PluginCapabilityKeys.IDLEFISH4_VERSION_NAME)
    }

    internal data class ProviderIdentity(
        val component: ComponentName,
        val uid: Int,
        val versionCode: Long,
        val lastUpdateTime: Long,
        val signerFingerprints: Set<String>,
    )

    /** Acceptance Bundle plus the runtime Binder so that callers can observe plugin death. */
    internal data class Admission(val acceptance: Bundle, val binder: IBinder) {

        /**
         * Cancels the admitted execution over the runtime Binder of its own dedicated binding, for an
         * admission that answered after the caller gave up waiting (Q59); the caller closes the lease.
         */
        fun abandon(executionId: String) {
            IIdlefish4RuntimePlugin.Stub.asInterface(binder).cancelScript(executionId)
        }
    }

    suspend fun select(context: Context): Selection {
        val appContext = context.applicationContext
        val discovered = host.selectOrThrow(
            context = appContext,
            engineId = Idlefish4PluginIds.ID,
            engine = Idlefish4PluginIds.ENGINE,
            variant = Idlefish4PluginIds.VARIANT_DEFAULT,
            label = "Idlefish4 Runtime",
        )
        validatePluginInfo(discovered)
        return Selection(discovered, captureIdentity(appContext, discovered.serviceInfo))
    }

    suspend fun runtimeInfo(context: Context, selection: Selection): Bundle {
        val appContext = context.applicationContext
        ensureEligibleForNewCall(appContext, selection)
        return host.call(
            context = appContext,
            target = selection.discovered,
            retryOnRemoteException = true,
        ) { runtime -> runtime.runtimeInfo }.also { runtimeInfo ->
            validateRuntimeInfo(selection, runtimeInfo)
        }
    }

    /**
     * Starts an execution and keeps a dedicated service binding alive until the returned lease
     * is closed, so the plugin process is not unbound while a long Idlefish4 script runs.
     */
    suspend fun runScript(
        context: Context,
        selection: Selection,
        request: Bundle,
        callback: IIdlefish4RuntimeCallback,
    ): AidlPluginHost.LeasedCall<Admission> {
        val appContext = context.applicationContext
        ensureEligibleForNewCall(appContext, selection)
        val executionId = request.getString(Idlefish4RuntimeContract.KEY_EXECUTION_ID).orEmpty()
        return host.callWithDedicatedBindingLease(
            context = appContext,
            target = selection.discovered,
            retryOnRemoteException = false,
        ) { runtime ->
            Admission(runtime.runScript(request, callback), runtime.asBinder())
        }.also { leased ->
            runCatching { validateAcceptance(leased.value.acceptance, executionId) }
                .onFailure { leased.bindingLease.close(); throw it }
        }
    }

    suspend fun cancel(
        context: Context,
        selection: Selection,
        executionId: String,
    ): Boolean {
        val appContext = context.applicationContext
        if (!matchesPinnedIdentity(appContext, selection)) return false
        return host.call(
            context = appContext,
            target = selection.discovered,
            enforceHostVersionCompatibility = false,
            enforceAuthorization = false,
            enforcePreBindValidator = false,
            retryOnRemoteException = false,
        ) { runtime -> runtime.cancelScript(executionId) }
    }

    private fun validateServiceForNewCall(context: Context, serviceInfo: ServiceInfo) {
        check(serviceInfo.exported) { "Idlefish4 runtime service is not exported" }
        check(serviceInfo.enabled && serviceInfo.applicationInfo.enabled) {
            "Idlefish4 runtime service is disabled"
        }
        check(serviceInfo.permission == Idlefish4RuntimeContract.PLUGIN_PERMISSION) {
            "Idlefish4 runtime service must require ${Idlefish4RuntimeContract.PLUGIN_PERMISSION}"
        }
        check(PluginTrustManager.isAuthorized(context, serviceInfo.packageName)) {
            "Idlefish4 Runtime plugin is not authorized: ${serviceInfo.packageName}"
        }
        check(PluginEnableStore.isEnabled(context, serviceInfo.packageName)) {
            "Idlefish4 Runtime plugin is disabled: ${serviceInfo.packageName}"
        }
    }

    private fun validatePluginInfo(discovered: AidlPluginHost.Discovered) {
        val info = requireNotNull(discovered.pluginInfo) { "Idlefish4 Runtime PluginInfo is missing" }
        check(info.id == Idlefish4PluginIds.ID) { "Unexpected Idlefish4 Runtime plugin id: ${info.id}" }
        check(info.engine == Idlefish4PluginIds.ENGINE) { "Unexpected Idlefish4 Runtime engine: ${info.engine}" }
        check(info.variant == Idlefish4PluginIds.VARIANT_DEFAULT) { "Unexpected Idlefish4 Runtime variant: ${info.variant}" }
        val supportedAbis = info.supportedAbis.orEmpty().toSet()
        check(supportedAbis.isNotEmpty() && Build.SUPPORTED_ABIS.any(supportedAbis::contains)) {
            "Idlefish4 Runtime does not provide a compatible ABI for ${Build.SUPPORTED_ABIS.joinToString()}"
        }
        val capabilities = requireNotNull(info.capabilities) { "Idlefish4 Runtime capabilities are missing" }
        check(
            capabilities.getInt(Idlefish4PluginCapabilityKeys.CONTRACT_VERSION, -1) ==
                Idlefish4RuntimeContract.PROTOCOL_VERSION,
        ) { "Idlefish4 Runtime protocol ${capabilities.getInt(Idlefish4PluginCapabilityKeys.CONTRACT_VERSION, -1)} is not supported" }
        check(
            capabilities.getString(Idlefish4PluginCapabilityKeys.SOURCE_TRANSPORT) ==
                Idlefish4RuntimeContract.SOURCE_TRANSPORT_FILE_PATH,
        ) { "Idlefish4 Runtime source transport is not file-path" }
        check(capabilities.getBoolean(Idlefish4PluginCapabilityKeys.SUPPORTS_CANCELLATION)) {
            "Idlefish4 Runtime does not support cancellation"
        }
        check(capabilities.getBoolean(Idlefish4PluginCapabilityKeys.SUPPORTS_STREAMING_LOG)) {
            "Idlefish4 Runtime does not stream console output"
        }
    }

    private fun validateRuntimeInfo(selection: Selection, runtimeInfo: Bundle) {
        check(
            runtimeInfo.getInt(Idlefish4RuntimeContract.KEY_PROTOCOL_VERSION, -1) ==
                Idlefish4RuntimeContract.PROTOCOL_VERSION,
        ) { "Unsupported Idlefish4 runtime protocol" }
        check(runtimeInfo.getBoolean(Idlefish4RuntimeContract.KEY_RUNTIME_READY)) {
            "Idlefish4 Runtime is not ready"
        }
        check(
            runtimeInfo.getString(Idlefish4RuntimeContract.KEY_PROCESS_NAME) ==
                selection.discovered.serviceInfo.processName,
        ) { "Idlefish4 Runtime is not running in its declared process" }
    }

    private fun validateAcceptance(acceptance: Bundle, executionId: String) {
        check(
            acceptance.getInt(Idlefish4RuntimeContract.KEY_PROTOCOL_VERSION, -1) ==
                Idlefish4RuntimeContract.PROTOCOL_VERSION,
        ) { "Idlefish4 Runtime returned an unsupported acceptance protocol" }
        check(acceptance.getString(Idlefish4RuntimeContract.KEY_EXECUTION_ID) == executionId) {
            "Idlefish4 Runtime returned a mismatched execution ID"
        }
        val accepted = acceptance.getBoolean(Idlefish4RuntimeContract.KEY_ACCEPTED)
        val errorCode = acceptance.getString(Idlefish4RuntimeContract.KEY_ERROR_CODE)
        check(accepted == errorCode.isNullOrEmpty()) {
            "Idlefish4 Runtime returned an inconsistent acceptance state"
        }
        check(
            acceptance.getString(Idlefish4RuntimeContract.KEY_ERROR_MESSAGE).orEmpty().toByteArray().size <=
                Idlefish4RuntimeContract.MAX_TERMINAL_MESSAGE_BYTES,
        ) { "Idlefish4 Runtime acceptance message exceeds its limit" }
    }

    private fun ensureEligibleForNewCall(context: Context, selection: Selection) {
        check(matchesPinnedIdentity(context, selection)) { "Idlefish4 Runtime package changed after selection" }
        validateServiceForNewCall(context, currentServiceInfo(context, selection.identity.component))
    }

    private fun matchesPinnedIdentity(context: Context, selection: Selection): Boolean = runCatching {
        val current = captureIdentity(context, currentServiceInfo(context, selection.identity.component))
        current == selection.identity
    }.getOrDefault(false)

    @Suppress("DEPRECATION")
    private fun currentServiceInfo(context: Context, component: ComponentName): ServiceInfo =
        context.packageManager.getServiceInfo(component, PackageManager.GET_META_DATA)

    @Suppress("DEPRECATION")
    private fun captureIdentity(context: Context, serviceInfo: ServiceInfo): ProviderIdentity {
        val packageInfo = context.packageManager.getPackageInfo(serviceInfo.packageName, 0)
        return ProviderIdentity(
            component = ComponentName(serviceInfo.packageName, serviceInfo.name),
            uid = serviceInfo.applicationInfo.uid,
            versionCode = PackageInfoCompat.getLongVersionCode(packageInfo),
            lastUpdateTime = packageInfo.lastUpdateTime,
            signerFingerprints = PluginTrustManager.resolveTrustInfo(context, serviceInfo.packageName)
                .fingerprintsSha256.toSet(),
        )
    }
}
