package com.voidx.motivanaut.feature.quote.presentation

import com.voidx.motivanaut.domain.model.Quote
import com.voidx.motivanaut.domain.model.UnsplashImage

sealed interface QuoteEffect {
    data object Loading : QuoteEffect
    data class DeckLoaded(
        val quotes: List<Quote>,
        val images: List<UnsplashImage>
    ) : QuoteEffect

    data class Error(val error: QuoteError) : QuoteEffect
    data class IndexAdvanced(val index: Int) : QuoteEffect
    data object SharingStarted : QuoteEffect
    data class SharingReadySignal(val uri: android.net.Uri) : QuoteEffect
    data object SharingComplete : QuoteEffect
}
