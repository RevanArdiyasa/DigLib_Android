package com.example.digilib.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey val id: String,
    val title: String,
    val author: String,
    val category: String,
    val rating: Double,
    val reviewCount: String,
    val synopsis: String,
    val coverName: String,
    val contentText: String,
    val tags: String
)