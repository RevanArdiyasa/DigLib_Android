package com.example.digilib.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface FavoriteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(favorite: FavoriteEntity)

    @Query("DELETE FROM favorites WHERE userEmail = :userEmail AND bookId = :bookId")
    suspend fun removeFavorite(userEmail: String, bookId: String)

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE userEmail = :userEmail AND bookId = :bookId)")
    suspend fun isFavorite(userEmail: String, bookId: String): Boolean

    @Query("""
        SELECT books.* FROM books
        INNER JOIN favorites ON books.id = favorites.bookId
        WHERE favorites.userEmail = :userEmail
    """)
    suspend fun getFavoriteBooks(userEmail: String): List<BookEntity>
}