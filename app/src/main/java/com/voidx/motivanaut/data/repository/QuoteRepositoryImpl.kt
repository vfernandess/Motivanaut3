package com.voidx.motivanaut.data.repository

import com.voidx.motivanaut.data.local.QuoteDao
import com.voidx.motivanaut.data.local.QuoteEntityMapper.toDomain
import com.voidx.motivanaut.domain.model.Quote
import com.voidx.motivanaut.domain.repository.QuoteRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QuoteRepositoryImpl @Inject constructor(
    private val dao: QuoteDao
) : QuoteRepository {

    override suspend fun getRandomQuotes(language: String, count: Int): List<Quote> =
        dao.getRandomQuotes(language, count).map { it.toDomain() }

    override suspend fun getQuoteById(id: String): Quote? =
        dao.getQuoteById(id)?.toDomain()
}
