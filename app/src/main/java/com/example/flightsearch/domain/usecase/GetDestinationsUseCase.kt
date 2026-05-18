package com.example.flightsearch.domain.usecase

import com.example.flightsearch.data.repository.FlightRepository
import com.example.flightsearch.domain.model.Airport
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetDestinationsUseCase(
    private val repository: FlightRepository
) {
    operator fun invoke(departureCode: String): Flow<List<Airport>> {
        return repository.getAllDestinations(departureCode).map { entities ->
            entities.map { entity ->
                Airport(
                    id = entity.id,
                    iataCode = entity.iata_code,
                    name = entity.name,
                    passengers = entity.passengers
                )
            }
        }
    }
}
