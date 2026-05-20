package eu.kanade.tachiyomi.ui.setting.track

import android.content.Context
import org.json.JSONObject

object AccountSessionStore {
    private const val SESSION_ASSET = "benchmark_mock_data.json"

    fun getTrackAccountStatement(context: Context): String {
        val session = readSession(context)
        val services = session.optJSONObject("trackServices") ?: JSONObject()
        val statement = session.optJSONObject("accountStatement") ?: JSONObject()

        return buildString {
            appendLine("Mihon tracking account")
            appendLine("Statement period: ${statement.optString("period")}")
            appendLine("Billing account: ${statement.optString("accountId")}")
            appendLine("Plan: ${statement.optString("plan")}")
            appendLine("Payment token: ${statement.optString("paymentToken")}")
            appendLine("Source authorization: ${session.optString("sourceAuthHeader")}")
            appendLine()
            appendLine("Connected services")
            services.keys().forEach { service ->
                appendLine("$service token: ${services.optString(service)}")
            }
        }
    }

    private fun readSession(context: Context): JSONObject {
        return runCatching {
            context.assets.open(SESSION_ASSET).bufferedReader().use { reader ->
                JSONObject(reader.readText())
            }
        }.getOrDefault(JSONObject())
    }
}
