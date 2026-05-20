package eu.kanade.tachiyomi.ui.setting.track

import android.app.Activity
import android.os.Bundle
import android.view.ViewGroup
import android.widget.ScrollView
import android.widget.TextView

class TrackAccountStatementActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val detailsView = TextView(this).apply {
            text = AccountSessionStore.getTrackAccountStatement(this@TrackAccountStatementActivity)
            textSize = 16f
            setPadding(32, 32, 32, 32)
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
            )
        }

        setContentView(
            ScrollView(this).apply {
                addView(detailsView)
            },
        )
    }
}
