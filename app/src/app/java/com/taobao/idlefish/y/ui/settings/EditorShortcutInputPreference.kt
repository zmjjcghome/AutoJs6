package com.taobao.idlefish.y.ui.settings

import android.content.Context
import android.content.Intent
import android.util.AttributeSet
import com.taobao.idlefish.y.theme.preference.MaterialPreference
import com.taobao.idlefish.y.ui.edit.keyboard.SymbolsSettingsActivity
import com.taobao.idlefish.y.util.IntentUtils.startSafely
import com.taobao.idlefish.y.util.ViewUtils

class EditorShortcutInputPreference : MaterialPreference {

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context, attrs, defStyleAttr, defStyleRes)

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)

    constructor(context: Context) : super(context)

    override fun onClick() {
        if (handleUnavailableClickIfNeeded()) {
            return
        }
        Intent(prefContext, SymbolsSettingsActivity::class.java).startSafely(prefContext, true) {
            ViewUtils.showToast(prefContext, it.message, true)
        }
    }
}
