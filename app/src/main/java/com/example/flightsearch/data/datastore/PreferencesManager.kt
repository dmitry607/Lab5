package com.example.flightsearch.data.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.text.get

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore("flight_prefs")

class PreferencesManager(context: Context) {
    private val dataStore = context.dataStore

    companion object {
        private val LAST_IATA = stringPreferencesKey("last_iata")
    }

    val lastIata: Flow<String> = dataStore.data
        .map { it[LAST_IATA] ?: "" }

    suspend fun saveLastIata(iata: String) {
        dataStore.edit { prefs ->
            prefs[LAST_IATA] = iata
        }
    }
}
