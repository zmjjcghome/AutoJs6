package com.taobao.idlefish.y.ui.widget

import android.content.Context
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView
import com.taobao.idlefish.y.theme.widget.withWidgetFallbackStyle
import com.taobao.idlefish.y.R
import java.util.Calendar

class CopyrightTextView : AppCompatTextView {

    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context.withWidgetFallbackStyle(defStyleAttr, defStyleRes), attrs, defStyleAttr)

    init {
        text = context.getString(R.string.text_copyright_dynamic, Calendar.getInstance().get(Calendar.YEAR))
    }

}