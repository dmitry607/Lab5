package com.example.flightsearch.domain.usecase

import com.example.flightsearch.data.repository.FlightRepository

class RemoveFromFavoritesUseCase(
    private val repository: FlightRepository
) {
    suspend operator fun invoke(departure: String, destination: String) {
        repository.removeFromFavorites(departure, destination)
    }
}
