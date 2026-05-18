package com.example.flightsearch.domain.usecase

import com.example.flightsearch.data.repository.FlightRepository

class IsFavoriteUseCase(
    private val repository: FlightRepository
) {
    suspend operator fun invoke(departure: String, destination: String): Boolean {
        return repository.isFavorite(departure, destination)
    }
}
