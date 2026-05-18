package com.example.flightsearch.data.repository

import com.example.flightsearch.data.dao.AirportDao
import com.example.flightsearch.data.dao.FavoriteDao
import com.example.flightsearch.data.dao.FavoriteRoute
import com.example.flightsearch.data.entity.Airport
import com.example.flightsearch.data.entity.Favorite
import kotlinx.coroutines.flow.Flow

class FlightRepositoryImpl(
    private val airportDao: AirportDao,
    private val favoriteDao: FavoriteDao
) : FlightRepository {

    override fun searchAirports(query: String): Flow<List<Airport>> =
        airportDao.searchAirports(query)

    override fun getAllDestinations(fromIata: String): Flow<List<Airport>> =
        airportDao.getAllDestinations(fromIata)

    override fun getFavoriteRoutes(): Flow<List<FavoriteRoute>> =
        favoriteDao.getFavoriteRoutes()

    override suspend fun addToFavorites(departure: String, destination: String) {
        favoriteDao.addFavorite(Favorite(departure_code = departure, destination_code = destination))
    }

    override suspend fun removeFromFavorites(departure: String, destination: String) {
        favoriteDao.removeFavorite(departure, destination)
    }

    override suspend fun isFavorite(departure: String, destination: String): Boolean {
        return favoriteDao.isFavorite(departure, destination) != null
    }
}
