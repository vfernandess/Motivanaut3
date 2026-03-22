package com.voidx.motivanaut.feature.quote.presentation

import android.graphics.Bitmap

sealed interface QuoteCommand {
    data object Load : QuoteCommand
    data object NextQuote : QuoteCommand
    data object Refresh : QuoteCommand
    data class ShareWithCapture(val bitmap: Bitmap) : QuoteCommand
    data object ShareComplete : QuoteCommand
}
