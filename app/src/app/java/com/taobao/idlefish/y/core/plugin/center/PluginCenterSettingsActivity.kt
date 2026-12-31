package com.taobao.idlefish.y.core.plugin.center

import android.content.Context
import android.content.Intent
import android.os.Bundle
import com.taobao.idlefish.y.theme.ThemeColorManager
import com.taobao.idlefish.y.ui.BaseActivity
import com.taobao.idlefish.y.util.IntentUtils.startSafely
import com.taobao.idlefish.y.util.ViewUtils.setToolbarAsBack
import com.taobao.idlefish.y.R
import com.taobao.idlefish.y.databinding.ActivityPluginCenterSettingsBinding

class PluginCenterSettingsActivity : BaseActivity() {

    private lateinit var binding: ActivityPluginCenterSettingsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityPluginCenterSettingsBinding.inflate(layoutInflater).also {
            setContentView(it.root)
            it.toolbar.setNavigationOnClickListener { finish() }
        }

        setToolbarAsBack(this, R.string.text_plugin_center_settings)

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_plugin_center_settings, PluginCenterSettingsFragment())
            .disallowAddToBackStack()
            .commit()
    }

    override fun onStart() {
        super.onStart()
        binding.toolbar.navigationIcon?.setTint(ThemeColorManager.getDayOrNightColorByLuminance(this))
    }

    companion object {
        fun launch(context: Context) {
            Intent(context, PluginCenterSettingsActivity::class.java)
                .startSafely(context)
        }
    }
}
