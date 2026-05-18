package com.example.flightsearch.domain.usecase

import com.example.flightsearch.data.repository.FlightRepository
import com.example.flightsearch.domain.model.FavoriteRoute
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetFavoritesUseCase(
    private val repository: FlightRepository
) {
    operator fun invoke(): Flow<List<FavoriteRoute>> {
        return repository.getFavoriteRoutes().map { routes ->
            routes.map { route ->
                FavoriteRoute(
                    id = route.id,
                    departureCode = route.departure_code,
                    destinationCode = route.destination_code,
                    departureName = route.departure_name,
                    destinationName = route.destination_name
                )
            }
        }
    }
}
