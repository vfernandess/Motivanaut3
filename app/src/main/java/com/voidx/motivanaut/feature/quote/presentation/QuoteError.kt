package com.voidx.motivanaut.feature.quote.presentation

sealed interface QuoteError {
    data object Generic : QuoteError
    data class Message(val value: String) : QuoteError
}
