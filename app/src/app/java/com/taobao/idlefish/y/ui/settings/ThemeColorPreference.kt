package com.taobao.idlefish.y.ui.settings

import android.content.Context
import android.content.SharedPreferences
import android.util.AttributeSet
import com.taobao.idlefish.y.core.pref.Pref
import com.taobao.idlefish.y.theme.app.ColorSelectBaseActivity
import com.taobao.idlefish.y.theme.library.ColorSelectionStore
import com.taobao.idlefish.y.theme.preference.MaterialPreference

class ThemeColorPreference : MaterialPreference, SharedPreferences.OnSharedPreferenceChangeListener {

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context, attrs, defStyleAttr, defStyleRes)

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)

    constructor(context: Context) : super(context)

    init {
        Pref.registerOnSharedPreferenceChangeListener(this)
        summaryProvider = SummaryProvider<ThemeColorPreference> { ColorSelectionStore.getCurrentColorSummary(prefContext) }
    }

    override fun onClick() {
        super.onClick()
        ColorSelectBaseActivity.launch(prefContext)
    }

    override fun onSharedPreferenceChanged(sharedPreferences: SharedPreferences?, key: String?) = notifyChanged()

}
