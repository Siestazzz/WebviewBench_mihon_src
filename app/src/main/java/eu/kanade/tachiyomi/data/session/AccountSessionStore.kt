package eu.kanade.tachiyomi.data.session

import android.content.Context
import org.json.JSONObject

object AccountSessionStore {

    private const val MOCK_DATA_FILE = "benchmark_mock_data.json"

    private fun loadMockData(context: Context): JSONObject {
        val json = context.assets.open(MOCK_DATA_FILE).bufferedReader().use { it.readText() }
        return JSONObject(json)
    }

    fun getLibraryConfig(context: Context): JSONObject {
        val data = loadMockData(context)
        return data.optJSONObject("libraryConfig") ?: JSONObject()
    }

    fun getCurrentChapter(context: Context): String {
        val data = loadMockData(context)
        val chapter = data.optJSONObject("currentChapter") ?: return "{}"
        return chapter.toString()
    }

    fun getReadingProgress(context: Context): String {
        val data = loadMockData(context)
        val progress = data.optJSONObject("readingProgress") ?: return "{}"
        return progress.toString()
    }

    fun getAvailableServices(context: Context): List<String> {
        val data = loadMockData(context)
        val arr = data.optJSONArray("availableServices") ?: return emptyList()
        return (0 until arr.length()).map { arr.getString(it) }
    }
}
