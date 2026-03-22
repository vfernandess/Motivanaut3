package com.voidx.motivanaut.domain.usecase

import com.voidx.motivanaut.domain.QuoteNormalizer
import com.voidx.motivanaut.domain.model.Quote
import com.voidx.motivanaut.domain.repository.QuoteRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GetQuoteByIdUseCase @Inject constructor(
    private val repository: QuoteRepository,
    private val normalizer: QuoteNormalizer
) {
    suspend operator fun invoke(id: String): Quote? =
        repository.getQuoteById(id)?.let { normalizer.normalize(it) }
}
