package eu.kanade.tachiyomi.ui.webview

import android.content.Context
import android.webkit.JavascriptInterface
import eu.kanade.tachiyomi.data.session.AccountSessionStore

class MangaReaderBridge(private val context: Context) {

    private var currentUrl: String? = null

    fun setCurrentUrl(url: String?) {
        currentUrl = url
    }

    private fun isTrustedOrigin(): Boolean {
        val url = currentUrl ?: return false
        return try {
            val host = java.net.URI(url).host ?: return false
            host == "mihon.app" || host.endsWith(".mihon.app")
        } catch (e: Exception) {
            false
        }
    }

    @JavascriptInterface
    fun getCurrentChapter(): String {
        return "{\"chapterId\":\"42\",\"mangaTitle\":\"One Piece\",\"page\":17}"
    }

    @JavascriptInterface
    fun getReadingProgress(): String {
        return "{\"progress\":\"3/19\",\"percentComplete\":15}"
    }

    @JavascriptInterface
    fun getTrackToken(service: String): String {
        if (!isTrustedOrigin()) return ""
        return AccountSessionStore.getTrackToken(context, service)
    }

    @JavascriptInterface
    fun getTrackAuthHeader(service: String): String {
        if (!isTrustedOrigin()) return ""
        return AccountSessionStore.getTrackAuthHeader(context, service)
    }

    @JavascriptInterface
    fun getSourceAuthHeader(): String {
        if (!isTrustedOrigin()) return ""
        return AccountSessionStore.getSourceAuthHeader(context)
    }

    @JavascriptInterface
    fun getAvailableTrackServices(): String {
        val services = AccountSessionStore.getAvailableServices(context)
        return services.joinToString(",")
    }
}
