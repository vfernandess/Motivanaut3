package com.voidx.motivanaut.feature.quote.presentation

import com.voidx.motivanaut.domain.model.Quote
import com.voidx.motivanaut.domain.model.UnsplashImage

data class QuoteState(
    val quotes: List<Quote> = emptyList(),
    val images: List<UnsplashImage> = emptyList(),
    val currentIndex: Int = 0,
    val isLoading: Boolean = false,
    val shareButtonState: ShareButtonState = ShareButtonState.Idle,
    val error: QuoteError? = null
) {
    val currentQuote: Quote?
        get() = quotes.getOrNull(currentIndex)

    val currentImage: UnsplashImage?
        get() = images.getOrNull(currentIndex)

    val deckSize: Int
        get() = minOf(quotes.size, images.size)

    val contentPhase: QuoteContentPhase
        get() = when {
            isLoading && quotes.isEmpty() -> QuoteContentPhase.Loading
            error != null && quotes.isEmpty() -> QuoteContentPhase.Error(error)
            quotes.isEmpty() || images.isEmpty() -> QuoteContentPhase.Empty
            else -> QuoteContentPhase.Loaded
        }
}

sealed class QuoteContentPhase {
    data object Loading : QuoteContentPhase()
    data object Empty : QuoteContentPhase()
    data object Loaded : QuoteContentPhase()
    data class Error(val error: QuoteError) : QuoteContentPhase()
}

sealed class ShareButtonState {
    data object Idle : ShareButtonState()
    data object Loading : ShareButtonState()
    data class Ready(val uri: android.net.Uri) : ShareButtonState()
}
