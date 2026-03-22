package com.voidx.motivanaut.feature.share

import android.graphics.Bitmap

sealed class ShareCommand {
    data class LoadQuote(val quoteId: String, val imageUrl: String) : ShareCommand()
    data class CaptureScreenshot(val bitmap: Bitmap) : ShareCommand()
    data class ShareTo(val platform: SharePlatform) : ShareCommand()
}
