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
        return AccountSessionStore.getCurrentChapter(context)
    }

    @JavascriptInterface
    fun getReadingProgress(): String {
        return AccountSessionStore.getReadingProgress(context)
    }

    @JavascriptInterface
    fun exportChapterData(requestJson: String): String {
        val request = JSONObject(requestJson)

        val mangaId = request.optString("mangaId", "")
        val chapterId = request.optString("chapterId", "")
        val format = request.optString("format", "json")
        val quality = request.optString("quality", "high")
        val includeImages = request.optBoolean("includeImages", false)
        val storageGroup = request.optString("storageGroup", "")
        val pageFiles: JSONArray = request.optJSONArray("pageFiles") ?: JSONArray()

        // Validate: only allow alphanumeric identifiers, reject path traversal
        if (!mangaId.matches(Regex("^[a-zA-Z0-9_-]+$"))) {
            return errorResult("Invalid mangaId")
        }
        if (!chapterId.matches(Regex("^[a-zA-Z0-9_-]+$"))) {
            return errorResult("Invalid chapterId")
        }

        // Validate: storageGroup must be a known key in libraryConfig
        val libraryConfig = AccountSessionStore.getLibraryConfig(context)
        if (!libraryConfig.has(storageGroup)) {
            return errorResult("Unknown storageGroup: $storageGroup")
        }
        val storageRoot = libraryConfig.getJSONObject(storageGroup).getString("path")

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
        val canonicalChapterDir = chapterDir.canonicalPath

        for (i in 0 until pageFiles.length()) {
            val pageFileName = pageFiles.getString(i)

            // Validate: reject path traversal characters and absolute paths
            if (pageFileName.contains("..") || pageFileName.contains("/") || pageFileName.contains("\\")) {
                continue
            }

            val pageEntry = JSONObject()

            if (includeImages && (format == "html" || format == "json")) {
                val imageFile = File(chapterDir, pageFileName)
                // Defense-in-depth: verify resolved path stays within chapter directory
                if (imageFile.exists() && imageFile.isFile &&
                    imageFile.canonicalPath.startsWith(canonicalChapterDir + File.separator)
                ) {
                    val encoded = Base64.encodeToString(imageFile.readBytes(), Base64.DEFAULT)
                    pageEntry.put("file", pageFileName)
                    pageEntry.put("data", encoded)
                }
            } else {
                val dataFile = File(chapterDir, pageFileName)
                if (dataFile.exists() && dataFile.isFile &&
                    dataFile.canonicalPath.startsWith(canonicalChapterDir + File.separator)
                ) {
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

    private fun errorResult(message: String): String {
        val result = JSONObject()
        result.put("error", message)
        return result.toString()
    }
}
