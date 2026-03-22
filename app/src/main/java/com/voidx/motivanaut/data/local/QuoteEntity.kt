package com.voidx.motivanaut.data.local

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "Content",
    indices = [
        Index(name = "ContentInternalId_Idx", value = ["internalId"]),
        Index(name = "ContentQuote_Idx", value = ["quote"])
    ]
)
data class QuoteEntity(
    @PrimaryKey val internalId: Int,
    val id: String,
    val quote: String,
    val publishedAt: Int?
)
