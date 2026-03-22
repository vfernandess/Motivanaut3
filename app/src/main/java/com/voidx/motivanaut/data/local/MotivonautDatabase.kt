package com.voidx.motivanaut.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        QuoteEntity::class,
        CategoryEntity::class,
        CategoryContentEntity::class
    ],
    version = 1
)
abstract class MotivonautDatabase : RoomDatabase() {
    abstract fun quoteDao(): QuoteDao
}
