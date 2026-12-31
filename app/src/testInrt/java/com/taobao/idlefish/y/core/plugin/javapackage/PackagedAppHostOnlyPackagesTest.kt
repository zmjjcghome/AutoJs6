package com.taobao.idlefish.y.core.plugin.javapackage

import com.taobao.idlefish.y.runtime.exception.PackagedAppFeature
import com.taobao.idlefish.y.runtime.exception.PackagedAppUnavailable
import com.taobao.idlefish.y.runtime.exception.PackagedAppUnavailableException
import com.taobao.idlefish.y.BuildConfig
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The packaged app template (the inrt flavor) and what it does not include (docs/inrt-slim/ROADMAP.md D43, D44, D49, P6.9,
 * P6.10): with the defaults of this flavor a script that names a class of a library only Idlefish6 includes is told so, in the
 * three shapes of the Rhino messages and through the lookup that misses it, and a feature only Idlefish6 has throws the
 * "only available in Idlefish6" error.
 *
 * zh-CN: 打包应用模板 (inrt 风味) 与它不包含的内容 (docs/inrt-slim/ROADMAP.md D43, D44, D49, P6.9, P6.10): 按本风味的默认值, 脚本引用只有
 * Idlefish6 包含的库中的类时得到说明 (Rhino 的三种消息形式, 以及经过未找到该类的查找), 只有 Idlefish6 才有的功能抛出 "只在 Idlefish6 中可用".
 */
class PackagedAppHostOnlyPackagesTest {

    private val none: (String) -> Pair<PluginJavaPackageCatalog.Entry, PluginJavaPackageState.Reason>? = { null }

    @Test
    fun thisIsThePackagedAppTemplate() {
        assertTrue(BuildConfig.isInrt)
    }

    @Test
    fun aClassOfZXingNamesTheLibraryAndTheAlternative() {
        val expected = "The Java class com.google.zxing.qrcode.QRCodeWriter belongs to ZXing, which is only available in Idlefish6, not in packaged applications. " +
            "To use ZXing, put its core jar (com.google.zxing:core) in the project and load it with runtime.loadJar: jars in the project are converted to DEX when the app is packaged."
        assertEquals(
            expected,
            PluginJavaPackageMessages.forMessage("TypeError: [JavaPackage com.google.zxing.qrcode.QRCodeWriter] is not a function, it is object.", none) { emptyList() },
        )
        assertEquals(
            expected,
            PluginJavaPackageMessages.forError(RuntimeException("Function importClass must be called with a class; had \"[JavaPackage com.google.zxing.qrcode.QRCodeWriter]\" instead."), none) { emptyList() },
        )
    }

    /** The lookup of `AndroidClassLoader` that misses a class keeps its name, which completes a message without a package. */
    @Test
    fun aMissedClassOfASmallLibraryIsNamedAfterTheLookup() {
        val name = "de.psdev.licensesdialog.LicensesDialog"
        val item = PluginJavaPackageCatalog.itemOf(name)
        assertTrue(item is PluginJavaPackageCatalog.HostOnly)
        assertNull(PluginJavaPackages.loadClass(name, item!!))
        assertTrue(PluginJavaPackages.recentMisses().contains(name))
        assertEquals(
            "The Java class de.psdev.licensesdialog.LicensesDialog belongs to LicensesDialog, which is only available in Idlefish6, not in packaged applications.",
            PluginJavaPackageMessages.forMessage("ReferenceError: \"LicensesDialog\" is not defined. (/sdcard/a.js#3)", none),
        )
    }

    /**
     * The runtime classpath of this flavor has none of the libraries and code moved to the app flavor (P6.9): a class of each
     * is not found. The bytecode gate (tools/size/inrt-excluded-packages.txt) checks that nothing refers to them.
     *
     * zh-CN: 本风味的运行时类路径上没有搬到 app 风味的库与代码 (P6.9): 每一项的类都找不到. 字节码门禁 (tools/size/inrt-excluded-packages.txt)
     * 检查没有代码引用它们.
     */
    @Test
    fun theTemplateLeavesTheseLibrariesOut() {
        listOf(
            "com.google.zxing.BarcodeFormat",
            "com.journeyapps.barcodescanner.CaptureManager",
            "de.psdev.licensesdialog.LicensesDialog",
            "org.jdeferred.impl.DeferredObject",
            "com.jaredrummler.android.colorpicker.ColorPickerDialog",
            "com.jaredrummler.android.widget.AnimatedSvgView",
            "com.wdullaer.materialdatetimepicker.date.DatePickerDialog",
            "com.taobao.idlefish.y.plugin.packagearchive.AndroidPackageArchive",
            "com.taobao.idlefish.y.core.companion.CompanionPackReader",
            "com.android.apksig.ApkVerifier",
            "com.mcal.apksigner.utils.KeyStoreHelper",
            "com.taobao.idlefish.y.plugin.apkbuilder.template.ApkBuildRequest",
            "com.taobao.idlefish.y.apkbuilder.template.RemoteApkBuildClient",
            "com.taobao.idlefish.y.apkbuilder.keystore.KeyStoreRepository",
            "io.noties.markwon.Markwon",
            "io.noties.prism4j.Prism4j",
            "org.commonmark.parser.Parser",
            "retrofit2.Retrofit",
            "com.taobao.idlefish.y.plugin.downloadkit.DownloadKey",
            "com.taobao.idlefish.y.core.plugin.center.PluginCenterActivity",
            "com.taobao.idlefish.y.network.UpdateChecker",
        ).forEach { name ->
            assertThrows(name, ClassNotFoundException::class.java) { Class.forName(name, false, javaClass.classLoader) }
        }
    }

    @Test
    fun aFeatureOnlyIdlefish6HasThrows() {
        val error = assertThrows(PackagedAppUnavailableException::class.java) { PackagedAppUnavailable.check(PackagedAppFeature.PYTHON) }
        assertEquals(PackagedAppFeature.PYTHON, error.feature)
    }

}
