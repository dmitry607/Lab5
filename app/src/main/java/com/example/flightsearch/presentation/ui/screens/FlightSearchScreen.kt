package com.example.flightsearch.presentation.ui.screens


import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.flightsearch.presentation.ui.components.AirportSearchBar
import com.example.flightsearch.presentation.ui.components.DestinationsList
import com.example.flightsearch.presentation.ui.components.EmptyState
import com.example.flightsearch.presentation.ui.components.ErrorState
import com.example.flightsearch.presentation.ui.components.FavoritesList
import com.example.flightsearch.presentation.ui.components.LoadingState
import com.example.flightsearch.presentation.viewmodel.FlightSearchViewModel
import com.example.flightsearch.presentation.viewmodel.FlightUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlightSearchScreen(viewModel: FlightSearchViewModel) {
    val query by viewModel.query.collectAsState()
    val suggestions by viewModel.suggestions.collectAsState()
    val selectedAirport by viewModel.selectedAirport.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Поиск рейсов") },
                actions = {
                    if (selectedAirport != null) {
                        TextButton(onClick = { viewModel.clearSelection() }) {
                            Text("Очистить")
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            AirportSearchBar(
                query = query,
                onQueryChange = { viewModel.onQueryChanged(it) },
                suggestions = suggestions,
                onSuggestionClick = { viewModel.selectAirport(it) }
            )

            Spacer(modifier = Modifier.height(8.dp))

            when (val state = uiState) {
                is FlightUiState.Loading -> {
                    LoadingState(modifier = Modifier.fillMaxSize())
                }

                is FlightUiState.AirportsList -> {
                    if (selectedAirport != null && state.list.isNotEmpty()) {
                        DestinationsList(
                            destinations = state.list,
                            selectedAirport = selectedAirport!!,
                            onFavoriteClick = { destination -> viewModel.toggleFavorite(destination) },
                            isFavorite = { destination ->
                                false
                            }
                        )
                    } else {
                        EmptyState(modifier = Modifier.fillMaxSize(), message = "Нет доступных направлений")
                    }
                }

                is FlightUiState.FavoritesList -> {
                    if (state.list.isNotEmpty()) {
                        FavoritesList(
                            favorites = state.list,
                            onRemove = { viewModel.removeFavorite(it) }
                        )
                    } else {
                        EmptyState(modifier = Modifier.fillMaxSize(), message = "Нет избранных маршрутов")
                    }
                }

                is FlightUiState.Error -> {
                    ErrorState(
                        modifier = Modifier.fillMaxSize(),
                        message = state.message,
                        onRetry = { viewModel.loadFavorites() }
                    )
                }
            }
        }
    }
}
