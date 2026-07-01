package com.example.digilib.data

import androidx.room.Entity

@Entity(
    tableName = "favorites",
    primaryKeys = ["userEmail", "bookId"]
)
data class FavoriteEntity(
    val userEmail: String,
    val bookId: String
)