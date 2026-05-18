package com.example.flightsearch.presentation.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.flightsearch.domain.model.FavoriteRoute

@Composable
fun FavoritesList(
    favorites: List<FavoriteRoute>,
    onRemove: (FavoriteRoute) -> Unit
) {
    Column {
        Text(
            text = "Избранные маршруты:",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(16.dp)
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(favorites) { route ->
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
                            Text(route.departureName, style = MaterialTheme.typography.titleMedium)
                            Text("(${route.departureCode})", style = MaterialTheme.typography.bodySmall)
                            Text("→", style = MaterialTheme.typography.bodyLarge)
                            Text(route.destinationName, style = MaterialTheme.typography.titleMedium)
                            Text("(${route.destinationCode})", style = MaterialTheme.typography.bodySmall)
                        }

                        IconButton(onClick = { onRemove(route) }) {
                            Icon(Icons.Default.Favorite, "Удалить", tint = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }
        }
    }
}
