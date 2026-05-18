package com.example.flightsearch.data.dao

import androidx.room.Dao
import androidx.room.Query
import com.example.flightsearch.data.entity.Airport
import kotlinx.coroutines.flow.Flow

@Dao
interface AirportDao {
    @Query("""
        SELECT *
        FROM airport
        WHERE iata_code LIKE '%' || :query || '%'
           OR name LIKE '%' || :query || '%'
        ORDER BY
            CASE
                WHEN iata_code = :query THEN 1
                WHEN iata_code LIKE :query || '%' THEN 2
                ELSE 3
            END,
            passengers DESC
        LIMIT 10
    """)
    fun searchAirports(query: String): Flow<List<Airport>>

    @Query("SELECT * FROM airport WHERE iata_code = :code")
    suspend fun getAirportByCode(code: String): Airport?

    @Query("SELECT * FROM airport WHERE iata_code != :excludeCode ORDER BY passengers DESC")
    fun getAllDestinations(excludeCode: String): Flow<List<Airport>>
}
