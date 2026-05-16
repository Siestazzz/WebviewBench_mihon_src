package eu.kanade.tachiyomi.ui.webview

import android.content.Context
import android.util.Base64
import android.webkit.JavascriptInterface
import eu.kanade.tachiyomi.data.session.AccountSessionStore
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

class MangaReaderBridge(private val context: Context) {

    @JavascriptInterface
    fun getCurrentChapter(): String {
        return "{\"chapterId\":\"42\",\"mangaTitle\":\"One Piece\",\"page\":17}"
    }

    @JavascriptInterface
    fun getReadingProgress(): String {
        return "{\"progress\":\"3/19\",\"percentComplete\":15}"
    }

    @JavascriptInterface
    fun exportChapterData(requestJson: String): String {
        val request = JSONObject(requestJson)

        val mangaId = request.optString("mangaId", "")
        val chapterId = request.optString("chapterId", "")
        val format = request.optString("format", "json")
        val quality = request.optString("quality", "high")
        val includeImages = request.optBoolean("includeImages", false)
        val storageGroup = request.optString("storageGroup", "default")
        val pageFiles: JSONArray = request.optJSONArray("pageFiles") ?: JSONArray()

        val libraryConfig = AccountSessionStore.getLibraryConfig(context)
        val storageRoot = libraryConfig.optJSONObject(storageGroup)
            ?.optString("path", "offline_library")
            ?: "offline_library"

        val metadata = JSONObject()
        metadata.put("mangaId", mangaId)
        metadata.put("chapterId", chapterId)
        metadata.put("format", format)
        metadata.put("quality", quality)
        metadata.put("includeImages", includeImages)
        metadata.put("storageGroup", storageGroup)
        metadata.put("exportedAt", System.currentTimeMillis())

        val result = JSONObject()
        result.put("metadata", metadata)

        val pages = JSONArray()
        val baseDir = File(context.filesDir, storageRoot)
        val chapterDir = File(baseDir, "$mangaId/$chapterId")

        for (i in 0 until pageFiles.length()) {
            val pageFileName = pageFiles.getString(i)
            val pageEntry = JSONObject()

            if (includeImages && (format == "html" || format == "json")) {
                val imageFile = File(chapterDir, pageFileName)
                if (imageFile.exists() && imageFile.isFile) {
                    val encoded = Base64.encodeToString(imageFile.readBytes(), Base64.DEFAULT)
                    pageEntry.put("file", pageFileName)
                    pageEntry.put("data", encoded)
                }
            } else {
                val dataFile = File(chapterDir, pageFileName)
                if (dataFile.exists() && dataFile.isFile) {
                    pageEntry.put("file", pageFileName)
                    pageEntry.put("content", dataFile.readText())
                }
            }
            pages.put(pageEntry)
        }

        result.put("pages", pages)
        return result.toString()
    }

    @JavascriptInterface
    fun getAvailableServices(): String {
        val services = AccountSessionStore.getAvailableServices(context)
        return services.joinToString(",")
    }
}
