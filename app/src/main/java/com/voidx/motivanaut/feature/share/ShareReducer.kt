package com.voidx.motivanaut.feature.share

import com.voidx.motivanaut.core.arch.SimpleReducer
import javax.inject.Inject

class ShareReducer @Inject constructor() : SimpleReducer<ShareState, ShareEffect>(ShareState()) {

    override fun reduce(effect: ShareEffect, currentState: ShareState): ShareState {
        return when (effect) {
            is ShareEffect.Loading -> currentState.copy(isLoading = true)
            is ShareEffect.QuoteLoaded -> currentState.copy(
                isLoading = false,
                quote = effect.quote,
                imageUrl = effect.imageUrl
            )
            is ShareEffect.ScreenshotCaptured -> currentState.copy(capturedImageUri = effect.uri)
            is ShareEffect.Error -> currentState.copy(isLoading = false)
        }
    }
}
