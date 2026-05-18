package com.example.flightsearch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.flightsearch.data.database.DatabaseProvider
import com.example.flightsearch.data.datastore.PreferencesManager
import com.example.flightsearch.data.repository.FlightRepositoryImpl
import com.example.flightsearch.presentation.ui.screens.FlightSearchScreen
import com.example.flightsearch.presentation.ui.theme.FlightSearchTheme
import com.example.flightsearch.presentation.viewmodel.FlightSearchViewModel
import com.example.flightsearch.presentation.viewmodel.FlightSearchViewModelFactory

class MainActivity : ComponentActivity() {

    private lateinit var repository: FlightRepositoryImpl
    private lateinit var preferencesManager: PreferencesManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val database = DatabaseProvider.getDatabase(this)
        repository = FlightRepositoryImpl(
            airportDao = database.airportDao(),
            favoriteDao = database.favoriteDao()
        )
        preferencesManager = PreferencesManager(this)

        setContent {
            FlightSearchTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FlightSearchApp(
                        repository = repository,
                        preferencesManager = preferencesManager
                    )
                }
            }
        }
    }
}

@Composable
fun FlightSearchApp(
    repository: FlightRepositoryImpl,
    preferencesManager: PreferencesManager
) {
    val factory = FlightSearchViewModelFactory(repository, preferencesManager)
    val viewModel: FlightSearchViewModel = viewModel(
        factory = factory,
        key = "flight_search_view_model"
    )

    FlightSearchScreen(viewModel = viewModel)
}
