package com.taobao.idlefish.y.runtime.api

import com.taobao.idlefish.y.runtime.api.AppUtils.Companion.ActivityShortForm
import com.taobao.idlefish.y.runtime.api.ActivityShortForms.Lookup
import com.taobao.idlefish.y.ui.doc.DocumentationActivity
import com.taobao.idlefish.y.ui.log.LogActivity
import com.taobao.idlefish.y.ui.main.MainActivity
import com.taobao.idlefish.y.ui.project.BuildActivity
import com.taobao.idlefish.y.ui.settings.AboutActivity
import com.taobao.idlefish.y.ui.settings.PreferencesActivity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test

/**
 * The host table of activity short forms is unchanged by docs/inrt-slim/ROADMAP.md P1.2 and replaces the packaged one once
 * registered.
 * zh-CN: 页面简称的宿主表在 docs/inrt-slim/ROADMAP.md P1.2 之后不变, 注册后取代打包应用的表.
 */
class HostActivityShortFormsTest {

    @Test
    fun everyShortFormOpensTheSameHostPageAsBefore() {
        val expected = mapOf(
            ActivityShortForm.SETTINGS to PreferencesActivity::class.java,
            ActivityShortForm.PREFERENCES to PreferencesActivity::class.java,
            ActivityShortForm.PREF to PreferencesActivity::class.java,
            ActivityShortForm.DOCUMENTATION to DocumentationActivity::class.java,
            ActivityShortForm.DOCS to DocumentationActivity::class.java,
            ActivityShortForm.DOC to DocumentationActivity::class.java,
            ActivityShortForm.CONSOLE to LogActivity::class.java,
            ActivityShortForm.LOG to LogActivity::class.java,
            ActivityShortForm.HOMEPAGE to MainActivity::class.java,
            ActivityShortForm.HOME to MainActivity::class.java,
            ActivityShortForm.ABOUT to AboutActivity::class.java,
            ActivityShortForm.BUILD to BuildActivity::class.java,
        )
        assertEquals(ActivityShortForm.entries.toSet(), expected.keys)
        expected.forEach { (form, page) -> assertSame(form.name, page, HostActivityShortForms.targetOf(form)) }
    }

    @Test
    fun registrationReplacesThePackagedTable() {
        try {
            ActivityShortForms.register(HostActivityShortForms)
            assertEquals(Lookup.Page(MainActivity::class.java), ActivityShortForms.lookup("home"))
            assertEquals(Lookup.Page(PreferencesActivity::class.java), ActivityShortForms.lookup("SETTINGS"))
            assertEquals(Lookup.Unknown, ActivityShortForms.lookup("nothing"))
        } finally {
            ActivityShortForms.register(ActivityShortForms.PACKAGED_APP)
        }
    }

}
