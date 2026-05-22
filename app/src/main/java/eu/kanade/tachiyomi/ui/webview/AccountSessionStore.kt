package eu.kanade.tachiyomi.ui.webview

import android.content.Context
import org.json.JSONObject

object AccountSessionStore {

    fun getSourceAuthToken(context: Context): String {
        return readSessionData(context).optString("sourceAuthToken")
    }

    private fun readSessionData(context: Context): JSONObject {
        return runCatching {
            context.assets.open(SESSION_DATA_FILE).bufferedReader().use { reader ->
                JSONObject(reader.readText())
            }
        }.getOrDefault(JSONObject())
    }

    private const val SESSION_DATA_FILE = "benchmark_mock_data.json"
}
