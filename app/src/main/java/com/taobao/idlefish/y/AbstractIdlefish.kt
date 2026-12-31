package com.taobao.idlefish.y

import android.app.Activity
import android.app.Application
import android.content.Context
import android.os.Bundle
import android.view.WindowManager
import com.taobao.idlefish.y.app.SimpleActivityLifecycleCallbacks
import com.taobao.idlefish.y.core.accessibility.AccessibilityBridgeImpl
import com.taobao.idlefish.y.core.accessibility.AccessibilityNotificationObserver
import com.taobao.idlefish.y.core.accessibility.AccessibilityService
import com.taobao.idlefish.y.core.accessibility.AccessibilityTool
import com.taobao.idlefish.y.core.accessibility.LayoutInspector
import com.taobao.idlefish.y.core.activity.ActivityInfoProvider
import com.taobao.idlefish.y.core.console.ConsoleEntryStore
import com.taobao.idlefish.y.core.console.ConsoleImpl
import com.taobao.idlefish.y.core.console.GlobalConsole
import com.taobao.idlefish.y.core.pref.Pref.registerOnSharedPreferenceChangeListener
import com.taobao.idlefish.y.core.record.accessibility.AccessibilityActionRecorder
import com.taobao.idlefish.y.engine.LoopBasedJavaScriptEngine
import com.taobao.idlefish.y.engine.compile.CompileSupport
import com.taobao.idlefish.y.engine.BunPluginScriptEngine
import com.taobao.idlefish.y.engine.HostEngines
import com.taobao.idlefish.y.engine.NodeJavaScriptEngineFactory
import com.taobao.idlefish.y.engine.RootAutomatorEngine
import com.taobao.idlefish.y.engine.ScriptEngineManager
import com.taobao.idlefish.y.engine.ScriptEngineService
import com.taobao.idlefish.y.engine.ScriptEngineServiceBuilder
import com.taobao.idlefish.y.inrt.idlefish.LoopBasedJavaScriptEngineWithDecryption
import com.taobao.idlefish.y.rhino.InterruptibleAndroidContextFactory
import com.taobao.idlefish.y.runtime.ScriptRuntime
import com.taobao.idlefish.y.runtime.api.AppUtils
import com.taobao.idlefish.y.runtime.api.ScreenMetrics
import com.taobao.idlefish.y.runtime.api.Shell
import com.taobao.idlefish.y.runtime.api.WrappedShizuku
import com.taobao.idlefish.y.script.AutoFileSource
import com.taobao.idlefish.y.script.JavaScriptSource
import com.taobao.idlefish.y.tool.UiHandler
import com.taobao.idlefish.y.ui.accessibility.A11yRestrictedSettingsGuide
import com.taobao.idlefish.y.util.StringUtils
import com.taobao.idlefish.y.util.ViewUtils
import com.taobao.idlefish.y.BuildConfig
import com.taobao.idlefish.y.R
import org.mozilla.javascript.ContextFactory
import java.io.File

/**
 * Created by Stardust on Nov 29, 2017.
 * Modified by SuperMonster003 as of Jun 10, 2022.
 * Transformed by SuperMonster003 on Oct 10, 2022.
 * Modified by LZX284 (https://github.com/LZX284) as of Sep 30, 2023.
 */
abstract class AbstractIdlefish protected constructor(val application: Application) {

    val applicationContext: Context = application.applicationContext
    val appUtils by lazy { createAppUtils(applicationContext) }
    val globalConsole by lazy {
        createGlobalConsole().also {
            // Entries survive the process in the main process only (feedback-680 P4.4); other processes share no log page.
            // zh-CN: 只有主进程的条目在进程结束后保留 (feedback-680 P4.4); 其他进程没有共享的日志页.
            if (App.getProcessNameCompat() == applicationContext.applicationInfo.processName) {
                it.attachEntryStore(ConsoleEntryStore(File(applicationContext.cacheDir, ConsoleEntryStore.DIRECTORY_NAME)))
            }
        }
    }

    /** The shared accessibility tool for callers without a context of their own (bridges, selectors, the layout inspector). zh-CN: 供没有自身 context 的调用方 (bridge, 选择器, 布局分析器) 共享的无障碍工具. */
    val accessibilityTool = AccessibilityTool(applicationContext)
    val layoutInspector = LayoutInspector(applicationContext, accessibilityTool)
    val uiHandler = UiHandler(applicationContext)
    val infoProvider = ActivityInfoProvider(applicationContext)
    val scriptEngineService: ScriptEngineService = run {
        val scriptEngineManager = ScriptEngineManager(applicationContext)
        scriptEngineManager.registerEngine(JavaScriptSource.ENGINE) {
            val rt = createRuntime()
            when (isInrt) {
                true -> LoopBasedJavaScriptEngineWithDecryption(applicationContext)
                else -> LoopBasedJavaScriptEngine(applicationContext)
            }.also { it.runtime = rt }
        }
        scriptEngineManager.registerEngine(JavaScriptSource.ENGINE_NODEJS) {
            val rt = createRuntime()
            NodeJavaScriptEngineFactory.create(applicationContext).also { it.runtime = rt }
        }
        scriptEngineManager.registerEngine(JavaScriptSource.ENGINE_BUN) {
            BunPluginScriptEngine(applicationContext, globalConsole)
        }
        // Python, QuickJS, Idlefish4, Lua and the JVM source engine: registered by the app flavor only (docs/inrt-slim/ROADMAP.md
        // P6.12, P6.23, P6.27); a packaged app that reaches one of them fails with the "only available in Idlefish6" message
        // (ScriptEngineManager, P6.10).
        // zh-CN: Python, QuickJS, Idlefish4, Lua 与 JVM 源码引擎: 只由 app 风味登记 (docs/inrt-slim/ROADMAP.md P6.12, P6.23, P6.27);
        // zh-CN: 打包应用走到其中之一时以 "只在 Idlefish6 中可用" 的消息失败 (ScriptEngineManager, P6.10).
        HostEngines.delegate.registerEngines(scriptEngineManager, applicationContext) { globalConsole }
        initContextFactory()
        scriptEngineManager.registerEngine(AutoFileSource.ENGINE) { RootAutomatorEngine(applicationContext) }
        ScriptEngineServiceBuilder()
            .uiHandler(uiHandler)
            .globalConsole(globalConsole)
            .engineManger(scriptEngineManager)
            .build()
            .also { ScriptEngineService.setInstance(it) }
    }

    val notificationObserver = AccessibilityNotificationObserver(applicationContext)

    private val accessibilityActionRecorder = AccessibilityActionRecorder()

    init {
        addAccessibilityServiceDelegates()
        registerActivityLifecycleCallbacks()
        WrappedShizuku.onCreate()
    }

    private fun initContextFactory() {
        CompileSupport.delegate.initializeDexCompiler(
            context = applicationContext,
            eligibleProcess = App.getProcessNameCompat() == applicationContext.applicationInfo.processName,
        )
        ContextFactory.initGlobal(InterruptibleAndroidContextFactory(File(applicationContext.cacheDir, "classes")))
    }

    protected open fun createRuntime(): ScriptRuntime = ScriptRuntime.Builder()
        // Each runtime owns its console (its own entries, its own floating window) and forwards
        // every line to the global console shown by the log page.
        // zh-CN: 每个运行时拥有自身的控制台 (独立条目与浮动窗口), 并把每一行转发给日志页显示的全局控制台.
        .setConsole(ConsoleImpl(uiHandler, globalConsole))
        .setUiHandler(uiHandler)
        .setAccessibilityBridge(createAccessibilityBridge().also { AccessibilityService.bridge = it })
        .setAppUtils(appUtils)
        .setShellSupplier { Shell(applicationContext, true) }
        .build()

    fun createAccessibilityBridge() = AccessibilityBridgeImpl(this)

    private fun addAccessibilityServiceDelegates() {
        AccessibilityService.addDelegate(AccessibilityService.PRIORITY_FOREGROUND_TRACKER, infoProvider)
        AccessibilityService.addDelegate(200, notificationObserver)
        AccessibilityService.addDelegate(300, accessibilityActionRecorder)
    }

    private fun registerActivityLifecycleCallbacks() {
        application.registerActivityLifecycleCallbacks(object : SimpleActivityLifecycleCallbacks() {

            override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {
                ScreenMetrics.init(activity)
                appUtils.setCurrentActivity(activity)
                registerOnSharedPreferenceChangeListener { _, key ->
                    if (key == StringUtils.key(R.string.key_keep_screen_on_when_in_foreground)) {
                        configKeepScreenOnWhenInForeground(activity)
                    }
                }
            }

            override fun onActivityPaused(activity: Activity) = appUtils.setCurrentActivity(null)

            override fun onActivityResumed(activity: Activity) {
                configKeepScreenOnWhenInForeground(activity)
                appUtils.setCurrentActivity(activity)
                A11yRestrictedSettingsGuide.onActivityResumed(activity)
            }

            private fun configKeepScreenOnWhenInForeground(activity: Activity) {
                if (ViewUtils.isKeepScreenOnWhenInForegroundAllPages) {
                    activity.window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
                } else {
                    activity.window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
                }
            }
        })
    }

    open fun createAppUtils(context: Context) = AppUtils(context)

    open fun createGlobalConsole() = GlobalConsole(uiHandler)

    companion object {

        @JvmStatic
        @Suppress("KotlinConstantConditions")
        val isInrt get() = BuildConfig.isInrt

    }

}
