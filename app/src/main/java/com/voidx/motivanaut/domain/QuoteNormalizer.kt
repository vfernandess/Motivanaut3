package com.voidx.motivanaut.domain

import com.voidx.motivanaut.domain.model.Quote

interface QuoteNormalizer {
    fun normalize(quote: Quote): Quote
}
