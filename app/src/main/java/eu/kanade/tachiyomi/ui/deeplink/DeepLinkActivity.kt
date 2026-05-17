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
        if (intent.action == Intent.ACTION_VIEW &&
            data?.scheme == "mihon" &&
            data.host == "help" &&
            data.path == "/webview"
        ) {
            val helpUrl = data.getQueryParameter("url")
            if (!helpUrl.isNullOrBlank()) {
                startActivity(
                    WebViewActivity.newHelpIntent(
                        context = this,
                        url = helpUrl,
                        readerNotice = data.getQueryParameter("notice"),
                        title = getString(R.string.app_name),
                    ),
                )
            }
            finish()
            return
        }

        intent.apply {
            flags = flags or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            setClass(applicationContext, MainActivity::class.java)
        }
        startActivity(intent)
        finish()
    }
}
