package com.voidx.motivanaut.feature.quote.ui

import android.content.Context
import android.content.Intent
import android.net.Uri

object ShareHelper {
    fun launchImageShare(context: Context, uri: Uri) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "image/*"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, null))
    }
}
