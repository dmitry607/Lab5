package com.example.flightsearch.data.repository

import com.example.flightsearch.data.dao.FavoriteRoute
import com.example.flightsearch.data.entity.Airport
import kotlinx.coroutines.flow.Flow

interface   FlightRepository {
    fun searchAirports(query: String): Flow<List<Airport>>
    fun getAllDestinations(fromIata: String): Flow<List<Airport>>
    fun getFavoriteRoutes(): Flow<List<FavoriteRoute>>
    suspend fun addToFavorites(departure: String, destination: String)
    suspend fun removeFromFavorites(departure: String, destination: String)
    suspend fun isFavorite(departure: String, destination: String): Boolean
}
