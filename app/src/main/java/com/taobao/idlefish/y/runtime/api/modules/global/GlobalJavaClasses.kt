package com.taobao.idlefish.y.runtime.api.modules.global

import com.taobao.idlefish.y.runtime.api.modules.ScriptNameLookup
import org.mozilla.javascript.NativeJavaClass
import org.mozilla.javascript.Scriptable
import org.mozilla.javascript.VarScope

/**
 * The Java classes readable as global names (`Intent`, `Bitmap`, `File`, ...), the name lookup prototype of the global
 * object (roadmap P3.0, the current `GlobalClasses` / `Classes`): no own properties, `in`, `hasOwnProperty` and
 * `Object.keys` see none of them, and each read wraps the class in a new `NativeJavaClass`, as the current getter proxy
 * does. A class the device cannot load (a class newer than its Android version) reads as not found, as the current
 * lookup's `runCatching` gives. [NAMES] lists the names in the order of `Classes`; `GlobalModuleTest` checks the list
 * and every class against the current fields.
 *
 * zh-CN: 可作为全局名称读取的 Java 类 (Intent, Bitmap, File 等), 即全局对象的名称查找原型 (P3.0, 对应现有 GlobalClasses / Classes): 没有自有属性,
 * in, hasOwnProperty 与 Object.keys 都看不到, 每次读取包装为新的 NativeJavaClass, 与现有 getter 代理相同. 设备无法加载的类 (比系统版本新的类)
 * 读取为不存在, 与现有查找的 runCatching 相同. [NAMES] 按 Classes 的顺序列出名称, GlobalModuleTest 核对名单与每个类.
 */
object GlobalJavaClasses : ScriptNameLookup {

    override fun lookup(scope: VarScope, name: String): Any? {
        val type = try {
            classOf(name)
        } catch (e: LinkageError) {
            null
        } ?: return Scriptable.NOT_FOUND
        return NativeJavaClass(scope, type)
    }

    /** The class of the global name [name], or null when it is not one of [NAMES]. */
    @JvmStatic
    fun classOf(name: String): Class<*>? = when (name) {
        "Manifest" -> android.Manifest::class.java
        "GestureResultCallback" -> android.accessibilityservice.AccessibilityService.GestureResultCallback::class.java
        "Notification" -> android.app.Notification::class.java
        "NotificationManager" -> android.app.NotificationManager::class.java
        "PendingIntent" -> android.app.PendingIntent::class.java
        "ComponentName" -> android.content.ComponentName::class.java
        "Context" -> android.content.Context::class.java
        "Intent" -> android.content.Intent::class.java
        "PackageManager" -> android.content.pm.PackageManager::class.java
        "ColorStateList" -> android.content.res.ColorStateList::class.java
        "Bitmap" -> android.graphics.Bitmap::class.java
        "BitmapFactory" -> android.graphics.BitmapFactory::class.java
        "Paint" -> android.graphics.Paint::class.java
        "PorterDuff" -> android.graphics.PorterDuff::class.java
        "Typeface" -> android.graphics.Typeface::class.java
        "ColorDrawable" -> android.graphics.drawable.ColorDrawable::class.java
        "Uri" -> android.net.Uri::class.java
        "Build" -> android.os.Build::class.java
        "Handler" -> android.os.Handler::class.java
        "Looper" -> android.os.Looper::class.java
        "Settings" -> android.provider.Settings::class.java
        "TextToSpeech" -> android.speech.tts.TextToSpeech::class.java
        "InputType" -> android.text.InputType::class.java
        "TextWatcher" -> android.text.TextWatcher::class.java
        "Linkify" -> android.text.util.Linkify::class.java
        "Base64" -> android.util.Base64::class.java
        "Log" -> android.util.Log::class.java
        "TypedValue" -> android.util.TypedValue::class.java
        "ContextThemeWrapper" -> android.view.ContextThemeWrapper::class.java
        "Gravity" -> android.view.Gravity::class.java
        "KeyEvent" -> android.view.KeyEvent::class.java
        "MotionEvent" -> android.view.MotionEvent::class.java
        "ScaleGestureDetector" -> android.view.ScaleGestureDetector::class.java
        "WindowManager" -> android.view.WindowManager::class.java
        "LayoutParams" -> android.view.WindowManager.LayoutParams::class.java
        "MimeTypeMap" -> android.webkit.MimeTypeMap::class.java
        "WebChromeClient" -> android.webkit.WebChromeClient::class.java
        "WebView" -> android.webkit.WebView::class.java
        "WebViewClient" -> android.webkit.WebViewClient::class.java
        "Toast" -> android.widget.Toast::class.java
        "BigTextStyle" -> androidx.core.app.NotificationCompat.BigTextStyle::class.java
        "NotificationCompat" -> androidx.core.app.NotificationCompat::class.java
        "FileProvider" -> androidx.core.content.FileProvider::class.java
        "ImageViewCompat" -> androidx.core.widget.ImageViewCompat::class.java
        "Snackbar" -> com.google.android.material.snackbar.Snackbar::class.java
        "MaterialDialog" -> com.afollestad.materialdialogs.MaterialDialog::class.java
        "LogConfigurator" -> com.taobao.idlefish.y.core.console.log.LogConfigurator::class.java
        "Version" -> io.github.g00fy2.versioncompare.Version::class.java
        "ByteArrayOutputStream" -> java.io.ByteArrayOutputStream::class.java
        "File" -> java.io.File::class.java
        "Runnable" -> java.lang.Runnable::class.java
        "SecurityException" -> java.lang.SecurityException::class.java
        "System" -> java.lang.System::class.java
        "Thread" -> java.lang.Thread::class.java
        "Throwable" -> java.lang.Throwable::class.java
        "URI" -> java.net.URI::class.java
        "StandardCharsets" -> java.nio.charset.StandardCharsets::class.java
        "TimeUnit" -> java.util.concurrent.TimeUnit::class.java
        "Locale" -> java.util.Locale::class.java
        "AtomicLong" -> java.util.concurrent.atomic.AtomicLong::class.java
        "ReentrantLock" -> java.util.concurrent.locks.ReentrantLock::class.java
        "Callback" -> okhttp3.Callback::class.java
        "FormBody" -> okhttp3.FormBody::class.java
        "MediaType" -> okhttp3.MediaType::class.java
        "MultipartBody" -> okhttp3.MultipartBody::class.java
        "OkHttpClient" -> okhttp3.OkHttpClient::class.java
        "Request" -> okhttp3.Request::class.java
        "RequestBody" -> okhttp3.RequestBody::class.java
        "Level" -> com.taobao.idlefish.y.core.console.log.Level::class.java
        "LogManager" -> com.taobao.idlefish.y.core.console.log.LogManager::class.java
        "GlobalAppContext" -> com.taobao.idlefish.y.app.GlobalAppContext::class.java
        "AccessibilityBridge" -> com.taobao.idlefish.y.core.accessibility.AccessibilityBridge::class.java
        "UiSelector" -> com.taobao.idlefish.y.core.accessibility.UiSelector::class.java
        "ApkBuilder" -> com.taobao.idlefish.y.apkbuilder.ApkBuilder::class.java
        "UiObject" -> com.taobao.idlefish.y.core.automator.UiObject::class.java
        "UiObjectCollection" -> com.taobao.idlefish.y.core.automator.UiObjectCollection::class.java
        "Crypto" -> com.taobao.idlefish.y.core.crypto.Crypto::class.java
        "EventEmitter" -> com.taobao.idlefish.y.core.eventloop.EventEmitter::class.java
        "MutableOkHttp" -> com.taobao.idlefish.y.core.http.MutableOkHttp::class.java
        "ColorDetector" -> com.taobao.idlefish.y.core.image.ColorDetector::class.java
        "ColorTable" -> com.taobao.idlefish.y.core.image.ColorTable::class.java
        "ImageWrapper" -> com.taobao.idlefish.y.core.image.ImageWrapper::class.java
        "Mat" -> com.taobao.idlefish.y.core.opencv.Mat::class.java
        "DynamicLayoutInflater" -> com.taobao.idlefish.y.core.ui.inflater.DynamicLayoutInflater::class.java
        "ContinuationResult" -> com.taobao.idlefish.y.rhino.continuation.Continuation.Result::class.java
        "ContinuationCreator" -> com.taobao.idlefish.y.runtime.api.modules.continuation.Creator::class.java
        "JavaScriptEngine" -> com.taobao.idlefish.y.engine.JavaScriptEngine::class.java
        "PFile" -> com.taobao.idlefish.y.pio.PFile::class.java
        "Pref" -> com.taobao.idlefish.y.core.pref.Pref::class.java
        "ProxyJavaObject" -> com.taobao.idlefish.y.rhino.ProxyJavaObject::class.java
        "ProxyObject" -> com.taobao.idlefish.y.rhino.ProxyObject::class.java
        "ScriptRuntime" -> com.taobao.idlefish.y.runtime.ScriptRuntime::class.java
        "AppUtils" -> com.taobao.idlefish.y.runtime.api.AppUtils::class.java
        "ScreenMetrics" -> com.taobao.idlefish.y.runtime.api.ScreenMetrics::class.java
        "Shell" -> com.taobao.idlefish.y.runtime.api.Shell::class.java
        "ScriptInterruptedException" -> com.taobao.idlefish.y.runtime.exception.ScriptInterruptedException::class.java
        "JavaScriptSource" -> com.taobao.idlefish.y.script.JavaScriptSource::class.java
        "ThemeColor" -> com.taobao.idlefish.y.theme.ThemeColor::class.java
        "App" -> com.taobao.idlefish.y.util.App::class.java
        "AndroidUtils" -> com.taobao.idlefish.y.util.AndroidUtils::class.java
        "ArrayUtils" -> com.taobao.idlefish.y.util.ArrayUtils::class.java
        "ColorUtils" -> com.taobao.idlefish.y.util.ColorUtils::class.java
        "ConsoleUtils" -> com.taobao.idlefish.y.util.ConsoleUtils::class.java
        "DeviceUtils" -> com.taobao.idlefish.y.util.DeviceUtils::class.java
        "DisplayUtils" -> com.taobao.idlefish.y.util.DisplayUtils::class.java
        "IntentUtils" -> com.taobao.idlefish.y.util.IntentUtils::class.java
        "JavaUtils" -> com.taobao.idlefish.y.util.JavaUtils::class.java
        "NetworkUtils" -> com.taobao.idlefish.y.util.NetworkUtils::class.java
        "NotificationUtils" -> com.taobao.idlefish.y.util.NotificationUtils::class.java
        "RhinoUtils" -> com.taobao.idlefish.y.util.RhinoUtils::class.java
        "RootMode" -> com.taobao.idlefish.y.util.RootUtils.RootMode::class.java
        "RootUtils" -> com.taobao.idlefish.y.util.RootUtils::class.java
        "StringUtils" -> com.taobao.idlefish.y.util.StringUtils::class.java
        "TextUtils" -> com.taobao.idlefish.y.util.TextUtils::class.java
        "BuildConfig" -> com.taobao.idlefish.y.BuildConfig::class.java
        "VolatileBox" -> com.taobao.idlefish.y.concurrent.VolatileBox::class.java
        "TopLevelScope" -> com.taobao.idlefish.y.rhino.TopLevelScope::class.java
        "Imgproc" -> org.opencv.imgproc.Imgproc::class.java
        "Imgcodecs" -> org.opencv.imgcodecs.Imgcodecs::class.java
        "CvType" -> org.opencv.core.CvType::class.java
        "ScriptEngineService" -> com.taobao.idlefish.y.engine.ScriptEngineService::class.java
        "JsAppBarLayout" -> com.taobao.idlefish.y.core.ui.widget.JsAppBarLayout::class.java
        "JsButton" -> com.taobao.idlefish.y.core.ui.widget.JsButton::class.java
        "JsCanvasView" -> com.taobao.idlefish.y.core.ui.widget.JsCanvasView::class.java
        "JsCardView" -> com.taobao.idlefish.y.core.ui.widget.JsCardView::class.java
        "JsCheckBox" -> com.taobao.idlefish.y.core.ui.widget.JsCheckBox::class.java
        "JsConsoleView" -> com.taobao.idlefish.y.core.ui.widget.JsConsoleView::class.java
        "JsDatePicker" -> com.taobao.idlefish.y.core.ui.widget.JsDatePicker::class.java
        "JsDrawerLayout" -> com.taobao.idlefish.y.core.ui.widget.JsDrawerLayout::class.java
        "JsEditText" -> com.taobao.idlefish.y.core.ui.widget.JsEditText::class.java
        "JsFloatingActionButton" -> com.taobao.idlefish.y.core.ui.widget.JsFloatingActionButton::class.java
        "JsFrameLayout" -> com.taobao.idlefish.y.core.ui.widget.JsFrameLayout::class.java
        "JsGridView" -> com.taobao.idlefish.y.core.ui.widget.JsGridView::class.java
        "JsImageButton" -> com.taobao.idlefish.y.core.ui.widget.JsImageButton::class.java
        "JsImageView" -> com.taobao.idlefish.y.core.ui.widget.JsImageView::class.java
        "JsLinearLayout" -> com.taobao.idlefish.y.core.ui.widget.JsLinearLayout::class.java
        "JsListView" -> com.taobao.idlefish.y.core.ui.widget.JsListView::class.java
        "JsProgressBar" -> com.taobao.idlefish.y.core.ui.widget.JsProgressBar::class.java
        "JsRadioButton" -> com.taobao.idlefish.y.core.ui.widget.JsRadioButton::class.java
        "JsRadioGroup" -> com.taobao.idlefish.y.core.ui.widget.JsRadioGroup::class.java
        "JsRatingBar" -> com.taobao.idlefish.y.core.ui.widget.JsRatingBar::class.java
        "JsRelativeLayout" -> com.taobao.idlefish.y.core.ui.widget.JsRelativeLayout::class.java
        "JsScrollView" -> com.taobao.idlefish.y.core.ui.widget.JsScrollView::class.java
        "JsSeekBar" -> com.taobao.idlefish.y.core.ui.widget.JsSeekBar::class.java
        "JsSpinner" -> com.taobao.idlefish.y.core.ui.widget.JsSpinner::class.java
        "JsSwitch" -> com.taobao.idlefish.y.core.ui.widget.JsSwitch::class.java
        "JsTabLayout" -> com.taobao.idlefish.y.core.ui.widget.JsTabLayout::class.java
        "JsTextClock" -> com.taobao.idlefish.y.core.ui.widget.JsTextClock::class.java
        "JsTimePicker" -> com.taobao.idlefish.y.core.ui.widget.JsTimePicker::class.java
        "JsToggleButton" -> com.taobao.idlefish.y.core.ui.widget.JsToggleButton::class.java
        "JsToolbar" -> com.taobao.idlefish.y.core.ui.widget.JsToolbar::class.java
        "JsViewPager" -> com.taobao.idlefish.y.core.ui.widget.JsViewPager::class.java
        "JsWebView" -> com.taobao.idlefish.y.core.ui.widget.JsWebView::class.java
        "EvaluatorException" -> org.mozilla.javascript.EvaluatorException::class.java
        // Documented as an alias of ImageWrapper; the current Classes.Image (`ImageWrapper::class` of the property)
        // is the class of the KClass value, kotlin.jvm.internal.ClassReference (ROADMAP appendix E, P3.0).
        "Image" -> com.taobao.idlefish.y.core.image.ImageWrapper::class.java
        "JsTextView" -> com.taobao.idlefish.y.core.ui.widget.JsTextView::class.java
        else -> null
    }

    @JvmField
    val NAMES: List<String> = listOf(
        "Manifest", "GestureResultCallback", "Notification", "NotificationManager", "PendingIntent", "ComponentName", "Context", "Intent",
        "PackageManager", "ColorStateList", "Bitmap", "BitmapFactory", "Paint", "PorterDuff", "Typeface", "ColorDrawable", "Uri", "Build", "Handler",
        "Looper", "Settings", "TextToSpeech", "InputType", "TextWatcher", "Linkify", "Base64", "Log", "TypedValue", "ContextThemeWrapper", "Gravity",
        "KeyEvent", "MotionEvent", "ScaleGestureDetector", "WindowManager", "LayoutParams", "MimeTypeMap", "WebChromeClient", "WebView",
        "WebViewClient", "Toast", "BigTextStyle", "NotificationCompat", "FileProvider", "ImageViewCompat", "Snackbar", "MaterialDialog",
        "LogConfigurator", "Version", "ByteArrayOutputStream", "File", "Runnable", "SecurityException", "System", "Thread", "Throwable", "URI",
        "StandardCharsets", "TimeUnit", "Locale", "AtomicLong", "ReentrantLock", "Callback", "FormBody", "MediaType", "MultipartBody",
        "OkHttpClient", "Request", "RequestBody", "Level", "LogManager", "GlobalAppContext", "AccessibilityBridge", "UiSelector", "ApkBuilder",
        "UiObject", "UiObjectCollection", "Crypto", "EventEmitter", "MutableOkHttp", "ColorDetector", "ColorTable", "ImageWrapper", "Mat",
        "DynamicLayoutInflater", "ContinuationResult", "ContinuationCreator", "JavaScriptEngine", "PFile", "Pref", "ProxyJavaObject", "ProxyObject",
        "ScriptRuntime", "AppUtils", "ScreenMetrics", "Shell", "ScriptInterruptedException", "JavaScriptSource", "ThemeColor", "App", "AndroidUtils",
        "ArrayUtils", "ColorUtils", "ConsoleUtils", "DeviceUtils", "DisplayUtils", "IntentUtils", "JavaUtils", "NetworkUtils", "NotificationUtils",
        "RhinoUtils", "RootMode", "RootUtils", "StringUtils", "TextUtils", "BuildConfig", "VolatileBox", "TopLevelScope", "Imgproc", "Imgcodecs",
        "CvType", "ScriptEngineService", "JsAppBarLayout", "JsButton", "JsCanvasView", "JsCardView", "JsCheckBox", "JsConsoleView", "JsDatePicker",
        "JsDrawerLayout", "JsEditText", "JsFloatingActionButton", "JsFrameLayout", "JsGridView", "JsImageButton", "JsImageView", "JsLinearLayout",
        "JsListView", "JsProgressBar", "JsRadioButton", "JsRadioGroup", "JsRatingBar", "JsRelativeLayout", "JsScrollView", "JsSeekBar", "JsSpinner",
        "JsSwitch", "JsTabLayout", "JsTextClock", "JsTimePicker", "JsToggleButton", "JsToolbar", "JsViewPager", "JsWebView", "EvaluatorException",
        "Image", "JsTextView",
    )

}
