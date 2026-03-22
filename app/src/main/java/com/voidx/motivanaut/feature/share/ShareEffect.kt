package com.voidx.motivanaut.feature.share

import android.net.Uri
import com.voidx.motivanaut.domain.model.Quote

sealed class ShareEffect {
    object Loading : ShareEffect()
    data class QuoteLoaded(val quote: Quote, val imageUrl: String) : ShareEffect()
    data class ScreenshotCaptured(val uri: Uri) : ShareEffect()
    data class Error(val message: String) : ShareEffect()
}
