package com.example.flightsearch.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.flightsearch.data.repository.FlightRepository
import com.example.flightsearch.data.datastore.PreferencesManager
import com.example.flightsearch.domain.usecase.*

class FlightSearchViewModelFactory(
    private val repository: FlightRepository,
    private val preferencesManager: PreferencesManager
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FlightSearchViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FlightSearchViewModel(
                searchAirportsUseCase = SearchAirportsUseCase(repository),
                getDestinationsUseCase = GetDestinationsUseCase(repository),
                getFavoritesUseCase = GetFavoritesUseCase(repository),
                addToFavoritesUseCase = AddToFavoritesUseCase(repository),
                removeFromFavoritesUseCase = RemoveFromFavoritesUseCase(repository),
                isFavoriteUseCase = IsFavoriteUseCase(repository),
                preferencesManager = preferencesManager
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
