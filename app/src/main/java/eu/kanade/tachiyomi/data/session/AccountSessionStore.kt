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

    fun getAvailableServices(context: Context): List<String> {
        val data = loadMockData(context)
        val arr = data.optJSONArray("availableServices") ?: return emptyList()
        return (0 until arr.length()).map { arr.getString(it) }
    }
}
