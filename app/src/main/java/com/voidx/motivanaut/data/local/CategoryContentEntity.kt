package com.voidx.motivanaut.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "CategoryContent",
    primaryKeys = ["categoryId", "contentId"],
    foreignKeys = [
        ForeignKey(
            entity = CategoryEntity::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"]
        ),
        ForeignKey(
            entity = QuoteEntity::class,
            parentColumns = ["internalId"],
            childColumns = ["contentId"]
        )
    ],
    indices = [
        Index(name = "CategoryContent_Category_Idx", value = ["categoryId"])
    ]
)
data class CategoryContentEntity(
    val categoryId: String,
    val contentId: Int,
    val sortOrder: Int,
    val sortCluster0: Int?,
    val sortCluster1: Int?,
    val sortCluster3: Int?,
    val sortClusterDef: Int?,
    val sortgen_Cluster0: Int?,
    val sortgen_Cluster1: Int?,
    val sortgen_Cluster3: Int?,
    val sortgen_ClusterDef: Int?
)
