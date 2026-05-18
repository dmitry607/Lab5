package com.example.flightsearch.presentation.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.flightsearch.domain.model.Airport

@Composable
fun DestinationsList(
    destinations: List<Airport>,
    selectedAirport: Airport,
    onFavoriteClick: (Airport) -> Unit,
    isFavorite: (Airport) -> Boolean
) {
    Column {
        Text(
            text = "Направления из ${selectedAirport.name}:",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(16.dp)
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(destinations) { destination ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(destination.name, style = MaterialTheme.typography.titleMedium)
                            Text("(${destination.iataCode})", style = MaterialTheme.typography.bodySmall)
                            Text("Пассажиров: ${String.format("%,d", destination.passengers)}")
                        }

                        IconButton(onClick = { onFavoriteClick(destination) }) {
                            Icon(
                                if (isFavorite(destination)) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = "Избранное",
                                tint = if (isFavorite(destination)) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    }
}
