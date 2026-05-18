package com.example.flightsearch.domain.usecase

import com.example.flightsearch.data.repository.FlightRepository
import com.example.flightsearch.domain.model.Airport
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SearchAirportsUseCase(
    private val repository: FlightRepository
) {
    operator fun invoke(query: String): Flow<List<Airport>> {
        return repository.searchAirports(query).map { entities ->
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
