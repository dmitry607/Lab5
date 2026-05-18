package com.example.flightsearch.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.flightsearch.data.entity.Favorite
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addFavorite(favorite: Favorite)

    @Query("DELETE FROM favorite WHERE departure_code = :departure AND destination_code = :destination")
    suspend fun removeFavorite(departure: String, destination: String)

    @Query("SELECT * FROM favorite WHERE departure_code = :departure AND destination_code = :destination")
    suspend fun isFavorite(departure: String, destination: String): Favorite?

    @Query("""
        SELECT 
            f.id,
            f.departure_code,
            f.destination_code,
            a1.name as departure_name,
            a2.name as destination_name
        FROM favorite f
        JOIN airport a1 ON f.departure_code = a1.iata_code
        JOIN airport a2 ON f.destination_code = a2.iata_code
        ORDER BY f.id DESC
    """)
    fun getFavoriteRoutes(): Flow<List<FavoriteRoute>>
}

data class FavoriteRoute(
    val id: Int,
    val departure_code: String,
    val destination_code: String,
    val departure_name: String,
    val destination_name: String
)
