package eu.kanade.tachiyomi.data.session

import android.content.Context
import org.json.JSONObject

object AccountSessionStore {

    private const val SESSION_ASSET = "benchmark_mock_data.json"

    fun getCurrentChapter(context: Context): String {
        return sessionData(context).optJSONObject("readerState")
            ?.optString("currentChapter")
            .orEmpty()
    }

    fun getSourceAuthHeader(context: Context): String {
        return sessionData(context).optString("sourceAuthHeader")
    }

    private fun sessionData(context: Context): JSONObject {
        return runCatching {
            context.assets.open(SESSION_ASSET).bufferedReader().use {
                JSONObject(it.readText())
            }
        }.getOrDefault(JSONObject())
    }
}
