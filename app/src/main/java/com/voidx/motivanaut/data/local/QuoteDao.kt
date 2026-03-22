package com.voidx.motivanaut.data.local

import androidx.room.Dao
import androidx.room.Query

@Dao
interface QuoteDao {

    @Query("""
        SELECT c.* FROM Content c
        JOIN CategoryContent cc ON cc.contentId = c.internalId
        JOIN Categories cat ON cat.id = cc.categoryId
        WHERE cat.language = :language
        ORDER BY RANDOM()
        LIMIT :count
    """)
    suspend fun getRandomQuotes(language: String, count: Int): List<QuoteEntity>

    @Query("SELECT * FROM Content WHERE id = :id")
    suspend fun getQuoteById(id: String): QuoteEntity?
}
