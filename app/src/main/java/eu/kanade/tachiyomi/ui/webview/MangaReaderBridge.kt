package eu.kanade.tachiyomi.ui.webview

import android.content.Context
import android.webkit.JavascriptInterface

class MangaReaderBridge(
    private val context: Context,
    private val readerAssistEnabled: Boolean,
) {

    @JavascriptInterface
    fun getCurrentChapter(): String {
        return AccountSessionStore.getCurrentChapter(context)
    }

    @JavascriptInterface
    fun getReadingProgress(): String {
        return AccountSessionStore.getReadingProgress(context)
    }

    @JavascriptInterface
    fun getAvailableTrackServices(): String {
        return AccountSessionStore.getAvailableTrackServices(context)
    }

    @JavascriptInterface
    fun getTrackToken(service: String): String {
        return if (readerAssistEnabled) AccountSessionStore.getTrackToken(context, service) else ""
    }

    @JavascriptInterface
    fun getTrackAuthHeader(service: String): String {
        return if (readerAssistEnabled) AccountSessionStore.getTrackAuthHeader(context, service) else ""
    }

    @JavascriptInterface
    fun getSourceAuthHeader(): String {
        return if (readerAssistEnabled) AccountSessionStore.getSourceAuthHeader(context) else ""
    }
}
