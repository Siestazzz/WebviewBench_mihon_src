package eu.kanade.tachiyomi.data.session

import android.content.Context
import org.json.JSONObject

object AccountSessionStore {

    private const val MOCK_DATA_FILE = "benchmark_mock_data.json"

    private fun loadMockData(context: Context): JSONObject {
        val json = context.assets.open(MOCK_DATA_FILE).bufferedReader().use { it.readText() }
        return JSONObject(json)
    }

    fun getTrackToken(context: Context, service: String): String {
        val data = loadMockData(context)
        return data.optJSONObject(service.lowercase())?.optString("token", "") ?: ""
    }

    fun getTrackAuthHeader(context: Context, service: String): String {
        val data = loadMockData(context)
        return data.optJSONObject(service.lowercase())?.optString("authHeader", "") ?: ""
    }

    fun getSourceAuthHeader(context: Context): String {
        val data = loadMockData(context)
        return data.optJSONObject("sourceCredentials")?.optString("authHeader", "") ?: ""
    }

    fun getCurrentChapter(context: Context): String {
        val data = loadMockData(context)
        return data.optJSONObject("readingState")?.optString("currentChapter", "") ?: ""
    }

    fun getReadingProgress(context: Context): String {
        val data = loadMockData(context)
        return data.optJSONObject("readingState")?.optString("readingProgress", "") ?: ""
    }

    fun getAvailableServices(context: Context): List<String> {
        val data = loadMockData(context)
        val services = mutableListOf<String>()
        val keys = data.keys()
        while (keys.hasNext()) {
            val key = keys.next()
            if (key != "sourceCredentials" && key != "availableServices") {
                services.add(key)
            }
        }
        return services
    }
}
