package com.taobao.idlefish.y.ui.settings.codegen

import android.content.Context
import android.util.AttributeSet
import com.taobao.idlefish.y.theme.preference.MaterialPreference

/** Opens the model manager without storing a separate preference value. */
class CodeGenModelsPreference : MaterialPreference {
    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context, attrs, defStyleAttr, defStyleRes)
    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr)
    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)
    constructor(context: Context) : super(context)

    override fun onClick() {
        CodeGenModelsActivity.launch(prefContext)
    }
}
