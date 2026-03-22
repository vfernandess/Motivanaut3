package com.voidx.motivanaut.domain.repository

import com.voidx.motivanaut.domain.model.Quote

interface QuoteRepository {
    suspend fun getRandomQuotes(language: String, count: Int): List<Quote>
    suspend fun getQuoteById(id: String): Quote?
}
