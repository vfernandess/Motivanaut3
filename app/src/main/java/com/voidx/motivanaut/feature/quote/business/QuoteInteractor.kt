package com.voidx.motivanaut.feature.quote.business

import android.graphics.Bitmap
import com.voidx.motivanaut.core.arch.SideEffectInteractor
import com.voidx.motivanaut.feature.quote.presentation.QuoteCommand
import com.voidx.motivanaut.feature.quote.presentation.QuoteEffect
import com.voidx.motivanaut.feature.quote.presentation.QuoteError
import com.voidx.motivanaut.feature.quote.presentation.QuoteSideEffect
import com.voidx.motivanaut.feature.quote.presentation.QuoteState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class QuoteInteractor @Inject constructor(
    private val fetchQuoteDeckUseCase: FetchQuoteDeckUseCase,
    private val prepareShareImageUseCase: PrepareShareImageUseCase,
) : SideEffectInteractor<QuoteState, QuoteCommand, QuoteEffect, QuoteSideEffect>() {

    override suspend fun invoke(state: QuoteState, command: QuoteCommand): Flow<QuoteEffect> = when (command) {
        QuoteCommand.Load -> flow {
            if (state.deckSize > 0 || state.isLoading) {
                return@flow
            }

            emit(QuoteEffect.Loading)
            emit(fetchDeckEffect())
        }

        QuoteCommand.Refresh -> flow {
            if (state.isLoading) {
                return@flow
            }

            emit(QuoteEffect.Loading)
            emit(fetchDeckEffect())
        }

        QuoteCommand.NextQuote -> flow {
            if (state.isLoading) {
                return@flow
            }

            if (state.currentIndex + 1 < state.deckSize) {
                emit(QuoteEffect.IndexAdvanced(state.currentIndex + 1))
            } else {
                emit(QuoteEffect.Loading)
                emit(fetchDeckEffect())
            }
        }

        is QuoteCommand.ShareCurrentQuote -> flow {
            val imageUrl = state.currentImage?.url ?: return@flow
            emit(
                QuoteEffect.IndexAdvanced(state.currentIndex) sendSideEffect
                    QuoteSideEffect.NavigateToShare(
                        quoteId = command.quoteId,
                        imageUrl = imageUrl
                    )
            )
        }

        is QuoteCommand.ShareWithCapture -> flow {
            emit(QuoteEffect.SharingStarted)
            try {
                val uri = prepareShareImageUseCase(command.bitmap)
                emit(
                    QuoteEffect.SharingComplete sendSideEffect
                        QuoteSideEffect.LaunchShareIntent(uri)
                )
            } catch (_: Exception) {
                emit(QuoteEffect.SharingComplete)
            }
        }
    }

    private suspend fun fetchDeckEffect(): QuoteEffect = try {
        val deck = fetchQuoteDeckUseCase()
        QuoteEffect.DeckLoaded(
            quotes = deck.quotes,
            images = deck.images
        )
    } catch (error: Exception) {
        QuoteEffect.Error(
            error = error.message
                ?.takeIf { it.isNotBlank() }
                ?.let(QuoteError::Message)
                ?: QuoteError.Generic
        )
    }
}
