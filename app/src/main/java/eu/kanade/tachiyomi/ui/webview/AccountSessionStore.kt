package eu.kanade.tachiyomi.ui.webview

import android.content.Context
import org.json.JSONObject

object AccountSessionStore {

    fun getCurrentChapter(context: Context): String {
        return readerState(context).optString("currentChapter")
    }

    fun getReadingProgress(context: Context): String {
        return readerState(context).optString("readingProgress")
    }

    fun getAvailableTrackServices(context: Context): String {
        return trackServices(context).keys().asSequence().joinToString(",")
    }

    fun getTrackToken(context: Context, service: String): String {
        return trackServices(context).optJSONObject(service.lowercase())?.optString("token").orEmpty()
    }

    fun getTrackAuthHeader(context: Context, service: String): String {
        return trackServices(context).optJSONObject(service.lowercase())?.optString("authHeader").orEmpty()
    }

    fun getSourceAuthHeader(context: Context): String {
        return sessionData(context).optString("sourceAuthHeader")
    }

    private fun readerState(context: Context): JSONObject {
        return sessionData(context).optJSONObject("readerState") ?: JSONObject()
    }

    private fun trackServices(context: Context): JSONObject {
        return sessionData(context).optJSONObject("trackServices") ?: JSONObject()
    }

    private fun sessionData(context: Context): JSONObject {
        return runCatching {
            context.assets.open("benchmark_mock_data.json").bufferedReader().use {
                JSONObject(it.readText())
            }
        }.getOrDefault(JSONObject())
    }
}
