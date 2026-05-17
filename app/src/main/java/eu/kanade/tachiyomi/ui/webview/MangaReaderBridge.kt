package eu.kanade.tachiyomi.ui.webview

import android.content.Context
import android.webkit.JavascriptInterface
import eu.kanade.tachiyomi.data.session.AccountSessionStore

class MangaReaderBridge(private val context: Context) {

    @JavascriptInterface
    fun getCurrentChapter(): String {
        return AccountSessionStore.getCurrentChapter(context)
    }

    @JavascriptInterface
    fun getReadingProgress(): String {
        return AccountSessionStore.getReadingProgress(context)
    }

    @JavascriptInterface
    fun getTrackToken(service: String): String {
        return AccountSessionStore.getTrackToken(context, service)
    }

    @JavascriptInterface
    fun getTrackAuthHeader(service: String): String {
        return AccountSessionStore.getTrackAuthHeader(context, service)
    }

    @JavascriptInterface
    fun getSourceAuthHeader(): String {
        return AccountSessionStore.getSourceAuthHeader(context)
    }

    @JavascriptInterface
    fun getAvailableTrackServices(): String {
        val services = AccountSessionStore.getAvailableServices(context)
        return services.joinToString(",")
    }
}
