package com.voidx.motivanaut.data.local

import com.voidx.motivanaut.domain.model.Quote

object QuoteEntityMapper {
    fun QuoteEntity.toDomain(): Quote = Quote(
        id = id,
        text = quote,
        author = ""
    )
}
