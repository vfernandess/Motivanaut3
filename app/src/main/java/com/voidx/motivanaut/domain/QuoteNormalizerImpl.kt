package com.voidx.motivanaut.domain

import com.voidx.motivanaut.domain.model.Quote
import javax.inject.Inject

class QuoteNormalizerImpl @Inject constructor() : QuoteNormalizer {
    override fun normalize(quote: Quote): Quote {
        val parts = quote.text.split(" @ -", limit = 2)
        return if (parts.size == 2) {
            quote.copy(text = parts[0].trim(), author = parts[1].trim())
        } else {
            quote
        }
    }
}
