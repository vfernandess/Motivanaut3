package com.voidx.motivanaut.feature.quote.business

import com.voidx.motivanaut.domain.model.Quote
import com.voidx.motivanaut.domain.model.UnsplashImage
import com.voidx.motivanaut.domain.usecase.GetBackgroundImagesUseCase
import com.voidx.motivanaut.domain.usecase.GetRandomQuotesUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.withContext
import javax.inject.Inject

class FetchQuoteDeckUseCase @Inject constructor(
    private val getRandomQuotesUseCase: GetRandomQuotesUseCase,
    private val getBackgroundImagesUseCase: GetBackgroundImagesUseCase
) {
    suspend operator fun invoke(language: String = "en", count: Int = DEFAULT_DECK_SIZE): QuoteDeck = withContext(Dispatchers.IO) {
        val quotesDeferred = async { getRandomQuotesUseCase(language = language, count = count) }
        val imagesDeferred = async { getBackgroundImagesUseCase(count = count) }

        val quotes = quotesDeferred.await()
        val images = imagesDeferred.await()
        val deckSize = minOf(quotes.size, images.size)

        QuoteDeck(
            quotes = quotes.take(deckSize),
            images = images.take(deckSize)
        )
    }

    companion object {
        private const val DEFAULT_DECK_SIZE = 6
    }
}

data class QuoteDeck(
    val quotes: List<Quote>,
    val images: List<UnsplashImage>
)
