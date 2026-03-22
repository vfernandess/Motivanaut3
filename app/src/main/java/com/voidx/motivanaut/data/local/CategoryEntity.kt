package com.voidx.motivanaut.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Categories")
data class CategoryEntity(
    @PrimaryKey val id: String,
    val slug: String,
    val name: String,
    val isFree: String,
    val picture: String,
    val pictureType: String,
    val language: String,
    val createdAt: Int,
    val updatedAt: Int?
)
