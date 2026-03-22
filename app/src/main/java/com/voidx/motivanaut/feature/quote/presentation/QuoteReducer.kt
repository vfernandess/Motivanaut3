package com.voidx.motivanaut.feature.quote.presentation

import com.voidx.motivanaut.core.arch.SimpleReducer
import javax.inject.Inject

class QuoteReducer @Inject constructor() : SimpleReducer<QuoteState, QuoteEffect>(QuoteState()) {

    override fun reduce(effect: QuoteEffect, currentState: QuoteState): QuoteState {
        return when (effect) {
            QuoteEffect.Loading -> currentState.copy(isLoading = true, error = null)
            is QuoteEffect.DeckLoaded -> currentState.copy(
                isLoading = false,
                quotes = effect.quotes,
                images = effect.images,
                currentIndex = 0,
                error = null
            )

            is QuoteEffect.Error -> currentState.copy(isLoading = false, error = effect.error)
            is QuoteEffect.IndexAdvanced -> currentState.copy(currentIndex = effect.index)
            QuoteEffect.SharingStarted -> currentState.copy(shareButtonState = ShareButtonState.Loading)
            is QuoteEffect.SharingReadySignal -> currentState.copy(shareButtonState = ShareButtonState.Ready(effect.uri))
            QuoteEffect.SharingComplete -> currentState.copy(shareButtonState = ShareButtonState.Idle)
        }
    }
}
