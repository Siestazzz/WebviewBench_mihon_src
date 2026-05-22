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
        if (data?.scheme == "mihon" && data.host == "help" && data.path == "/webview") {
            val url = data.getQueryParameter("url")
            if (url != null) {
                startActivity(WebViewActivity.newIntent(this, url, title = getString(R.string.app_name)))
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
}
