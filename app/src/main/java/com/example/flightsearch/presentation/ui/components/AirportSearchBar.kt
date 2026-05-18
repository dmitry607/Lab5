package com.example.flightsearch.presentation.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.flightsearch.domain.model.Airport

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AirportSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    suggestions: List<Airport>,
    onSuggestionClick: (Airport) -> Unit
) {
    Column {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            placeholder = { Text("IATA код или название аэропорта") },
            leadingIcon = { Icon(Icons.Default.Search, null) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        if (suggestions.isNotEmpty()) {
            Card(modifier = Modifier.fillMaxWidth()) {
                LazyColumn {
                    items(suggestions) { airport ->
                        Text(
                            text = "${airport.name} (${airport.iataCode})",
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onSuggestionClick(airport) }
                                .padding(16.dp)
                        )
                        HorizontalDivider()
                    }
                }
            }
        }
    }
}
