package com.example.flightsearch.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flightsearch.data.datastore.PreferencesManager
import com.example.flightsearch.domain.model.Airport
import kotlinx.coroutines.Job
import com.example.flightsearch.domain.model.FavoriteRoute
import com.example.flightsearch.domain.usecase.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed class FlightUiState {
    object Loading : FlightUiState()
    data class AirportsList(val list: List<Airport>) : FlightUiState()
    data class FavoritesList(val list: List<FavoriteRoute>) : FlightUiState()
    data class Error(val message: String) : FlightUiState()
}

class FlightSearchViewModel(
    private val searchAirportsUseCase: SearchAirportsUseCase,
    private val getDestinationsUseCase: GetDestinationsUseCase,
    private val getFavoritesUseCase: GetFavoritesUseCase,
    private val addToFavoritesUseCase: AddToFavoritesUseCase,
    private val removeFromFavoritesUseCase: RemoveFromFavoritesUseCase,
    private val isFavoriteUseCase: IsFavoriteUseCase,
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query = _query.asStateFlow()

    private val _suggestions = MutableStateFlow<List<Airport>>(emptyList())
    val suggestions = _suggestions.asStateFlow()

    private val _selectedAirport = MutableStateFlow<Airport?>(null)
    val selectedAirport = _selectedAirport.asStateFlow()

    private val _uiState = MutableStateFlow<FlightUiState>(FlightUiState.Loading)
    val uiState = _uiState.asStateFlow()

    private var searchJob: Job? = null

    init {
        restoreLastSelected()
    }

    private fun restoreLastSelected() {
        viewModelScope.launch {
            preferencesManager.lastIata.collect { iata ->
                if (iata.isNotBlank()) {
                    searchAirportsUseCase(iata).collect { airports ->
                        val airport = airports.firstOrNull()
                        airport?.let {
                            _selectedAirport.value = it
                            _query.value = "${it.name} (${it.iataCode})"
                            loadDestinations(it.iataCode)
                        } ?: loadFavorites()
                    }
                } else {
                    loadFavorites()
                }
            }
        }
    }

    fun onQueryChanged(newQuery: String) {
        _query.value = newQuery

        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            searchAirportsUseCase(newQuery).collect { airports ->
                _suggestions.value = airports
            }
        }

        if (newQuery.isBlank()) {
            clearSelection()
        }
    }

    fun selectAirport(airport: Airport) {
        _selectedAirport.value = airport
        _query.value = "${airport.name} (${airport.iataCode})"
        _suggestions.value = emptyList()

        viewModelScope.launch {
            preferencesManager.saveLastIata(airport.iataCode)
        }
        loadDestinations(airport.iataCode)
    }

    private fun loadDestinations(iata: String) {
        viewModelScope.launch {
            _uiState.value = FlightUiState.Loading
            getDestinationsUseCase(iata).collect { destinations ->
                _uiState.value = if (destinations.isEmpty()) {
                    FlightUiState.AirportsList(emptyList())
                } else {
                    FlightUiState.AirportsList(destinations)
                }
            }
        }
    }

    fun toggleFavorite(destination: Airport) {
        val departure = _selectedAirport.value ?: return
        viewModelScope.launch {
            if (isFavoriteUseCase(departure.iataCode, destination.iataCode)) {
                removeFromFavoritesUseCase(departure.iataCode, destination.iataCode)
            } else {
                addToFavoritesUseCase(departure.iataCode, destination.iataCode)
            }
            loadDestinations(departure.iataCode)
        }
    }

    fun removeFavorite(route: FavoriteRoute) {
        viewModelScope.launch {
            removeFromFavoritesUseCase(route.departureCode, route.destinationCode)
            loadFavorites()
        }
    }

    fun loadFavorites() {
        viewModelScope.launch {
            _uiState.value = FlightUiState.Loading
            getFavoritesUseCase().collect { favorites ->
                _uiState.value = if (favorites.isEmpty()) {
                    FlightUiState.FavoritesList(emptyList())
                } else {
                    FlightUiState.FavoritesList(favorites)
                }
            }
        }
    }

    fun clearSelection() {
        _selectedAirport.value = null
        _query.value = ""
        _suggestions.value = emptyList()
        viewModelScope.launch {
            preferencesManager.saveLastIata("")
        }
        loadFavorites()
    }

    suspend fun isFavorite(departure: String, destination: String): Boolean {
        return isFavoriteUseCase(departure, destination)
    }
}
