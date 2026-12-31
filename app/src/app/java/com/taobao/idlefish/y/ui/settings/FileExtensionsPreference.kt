package com.taobao.idlefish.y.ui.settings

import android.content.Context
import android.util.AttributeSet
import com.afollestad.materialdialogs.MaterialDialog
import com.taobao.idlefish.y.theme.preference.MaterialListPreference
import com.taobao.idlefish.y.util.ViewUtils
import com.taobao.idlefish.y.R

class FileExtensionsPreference : MaterialListPreference {

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context, attrs, defStyleAttr, defStyleRes)

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)

    constructor(context: Context) : super(context)

    override fun onChangeConfirmed(dialog: MaterialDialog) {
        ViewUtils.showToast(prefContext, R.string.text_refresh_explorer_may_needed, true)
        super.onChangeConfirmed(dialog)
    }

}