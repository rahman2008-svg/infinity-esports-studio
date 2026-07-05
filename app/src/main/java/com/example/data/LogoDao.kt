package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LogoDao {
    @Query("SELECT * FROM saved_logos ORDER BY lastModified DESC")
    fun getAllLogos(): Flow<List<SavedLogo>>

    @Query("SELECT * FROM saved_logos WHERE id = :id")
    suspend fun getLogoById(id: Int): SavedLogo?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLogo(logo: SavedLogo): Long

    @Query("DELETE FROM saved_logos WHERE id = :id")
    suspend fun deleteLogoById(id: Int)
}
