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

        intent.data?.let { data ->
            val deeplinkUrl = data.getQueryParameter("url")
            if (data.scheme == "mihon" && data.host == "help" && data.path == "/webview" && deeplinkUrl != null) {
                startActivity(
                    WebViewActivity.newIntent(
                        this,
                        url = deeplinkUrl,
                        title = getString(R.string.app_name),
                    ),
                )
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
