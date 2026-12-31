package com.taobao.idlefish.y.ui.settings

import android.content.Context
import android.util.AttributeSet
import com.afollestad.materialdialogs.MaterialDialog
import com.taobao.idlefish.y.theme.preference.MaterialListPreference
import com.taobao.idlefish.y.timing.ExactAlarmPermissionHelper
import com.taobao.idlefish.y.timing.TimedTaskScheduler
import com.taobao.idlefish.y.R

class TimedTaskBackendPreference : MaterialListPreference {

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context, attrs, defStyleAttr, defStyleRes)

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)

    constructor(context: Context) : super(context)

    override fun onChangeConfirmed(dialog: MaterialDialog) {
        super.onChangeConfirmed(dialog)

        when (dialog.items?.get(dialog.selectedIndex)?.toString()) {
            prefContext.getString(R.string.entry_timed_task_backend_alarm) -> {
                ExactAlarmPermissionHelper.checkExactAlarmPermission(prefContext)
            }
        }
        TimedTaskScheduler.init(prefContext)
    }

}