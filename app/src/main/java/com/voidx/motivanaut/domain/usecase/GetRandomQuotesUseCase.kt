package com.voidx.motivanaut.domain.usecase

import com.voidx.motivanaut.domain.QuoteNormalizer
import com.voidx.motivanaut.domain.model.Quote
import com.voidx.motivanaut.domain.repository.QuoteRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GetRandomQuotesUseCase @Inject constructor(
    private val repository: QuoteRepository,
    private val normalizer: QuoteNormalizer
) {
    suspend operator fun invoke(language: String = "en", count: Int = 6): List<Quote> =
        repository.getRandomQuotes(language, count).map { normalizer.normalize(it) }
}
