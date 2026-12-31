package com.taobao.idlefish.y.ui.settings

import android.content.Context
import android.util.AttributeSet
import com.taobao.idlefish.y.core.pref.keys.MiscStateKeys
import com.taobao.idlefish.y.theme.preference.MaterialPreference
import com.taobao.idlefish.y.util.ViewUtils
import com.taobao.idlefish.y.R

/**
 * Created by SuperMonster003 on May 8, 2023.
 */
class ClearUpdatesCheckedStatesPreference : MaterialPreference {

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context, attrs, defStyleAttr, defStyleRes)

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)

    constructor(context: Context) : super(context)

    override fun onClick() {
        MiscStateKeys.clearUpdatesCheckedStates()
        ViewUtils.showToast(context, R.string.text_updates_checked_states_cleared)
        super.onClick()
    }

}
