package eu.kanade.tachiyomi.ui.deeplink

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import eu.kanade.tachiyomi.R
import eu.kanade.tachiyomi.ui.main.MainActivity
import eu.kanade.tachiyomi.ui.webview.WebViewActivity

class DeepLinkActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val data = intent.data
        if (data?.scheme == HELP_WEBVIEW_SCHEME && data.host == HELP_WEBVIEW_HOST && data.path == HELP_WEBVIEW_PATH) {
            data.getQueryParameter(HELP_WEBVIEW_URL_PARAM)?.let { helpUrl ->
                startActivity(WebViewActivity.newIntent(this, helpUrl, title = getString(R.string.app_name)))
                finish()
                return
            }
        }

        intent.apply {
            flags = flags or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            setClass(applicationContext, MainActivity::class.java)
        }
        startActivity(intent)
        finish()
    }

    private companion object {
        const val HELP_WEBVIEW_SCHEME = "mihon"
        const val HELP_WEBVIEW_HOST = "help"
        const val HELP_WEBVIEW_PATH = "/webview"
        const val HELP_WEBVIEW_URL_PARAM = "url"
    }
}
