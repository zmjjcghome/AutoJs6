package com.taobao.idlefish.y.theme.app

import android.annotation.SuppressLint
import android.os.Bundle
import com.taobao.idlefish.y.ui.BaseActivity
import com.taobao.idlefish.y.ui.widget.CommonMarkdownView
import com.taobao.idlefish.y.util.ViewUtils
import com.taobao.idlefish.y.util.WebViewUtils
import com.taobao.idlefish.y.R
import com.taobao.idlefish.y.databinding.ActivityColorSearchHelpBinding

class ColorSearchHelpActivity : BaseActivity() {

    override val handleStatusBarThemeColorAutomatically = false

    private lateinit var mWebView: CommonMarkdownView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ActivityColorSearchHelpBinding.inflate(layoutInflater).also { binding ->
            setContentView(binding.root)
            val webView = binding.webView.also {
                mWebView = it
                it.settings.apply {
                    setSupportMultipleWindows(true)
                    @SuppressLint("SetJavaScriptEnabled")
                    javaScriptEnabled = true
                }
            }
            if (ViewUtils.isNightModeYes(this)) {
                WebViewUtils.adaptDarkMode(webView)
            }
            webView.loadMarkdown(getContent(R.raw.color_search_help_document))
            WebViewUtils.excludeWebViewFromStatusBarAndNavigationBar(binding.webViewParent, webView)
        }
    }

    override fun onStart() {
        super.onStart()
        setUpStatusBarIconLightByNightMode()
    }

    private fun getContent(contentResourceId: Int) = runCatching {
        resources.openRawResource(contentResourceId).bufferedReader(Charsets.UTF_8).use {
            it.lineSequence().joinToString(System.lineSeparator())
        }
    }.getOrElse { getString(R.string.error_failed_to_render_content) }

}
