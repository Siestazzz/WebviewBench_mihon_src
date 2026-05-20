package eu.kanade.presentation.webview

import android.content.Intent
import android.net.Uri
import android.webkit.ValueCallback
import android.webkit.WebChromeClient

const val READER_FILE_CHOOSER_REQUEST = 4101

object ReaderFileSelectionStore {
    var readerFileUploadCallback: ValueCallback<Array<Uri>>? = null

    fun onFileSelectionResult(resultCode: Int, data: Intent?) {
        val callback = readerFileUploadCallback ?: return
        readerFileUploadCallback = null
        callback.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(resultCode, data))
    }
}
