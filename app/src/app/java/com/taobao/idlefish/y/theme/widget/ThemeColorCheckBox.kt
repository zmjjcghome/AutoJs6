package com.taobao.idlefish.y.theme.widget

import android.content.Context
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatCheckBox
import com.taobao.idlefish.y.theme.ThemeColor
import com.taobao.idlefish.y.theme.ThemeColorHelper
import com.taobao.idlefish.y.theme.ThemeColorManager
import com.taobao.idlefish.y.theme.ThemeColorMutable

/**
 * Created by SuperMonster003 on May 8, 2025.
 */
class ThemeColorCheckBox : AppCompatCheckBox, ThemeColorMutable {

    constructor(context: Context) : super(context) {
        init()
    }

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs) {
        init()
    }

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr) {
        init()
    }

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context.withWidgetFallbackStyle(defStyleAttr, defStyleRes), attrs, defStyleAttr) {
        init()
    }

    private fun init() {
        ThemeColorManager.add(this)
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        ThemeColorHelper.onAttachedToWindow(this)
    }

    override fun setThemeColor(color: ThemeColor) {
        ThemeColorHelper.setColorPrimary(this, color.colorPrimary, true)
    }

}
