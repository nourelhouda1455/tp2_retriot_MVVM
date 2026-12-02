package com.example.patients.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

class UserPreferencesRepository(
    private val dataStore: DataStore<Preferences>
) {

    val parametres: Flow<Parametres> = dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(androidx.datastore.preferences.core.emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            Parametres(
                tri = Tri.valueOf(
                    preferences[Cles.TRI] ?: Tri.NOM.name
                ),
                themeSombre = preferences[Cles.THEME_SOMBRE] ?: false,
                derniereSynchro = preferences[Cles.DERNIERE_SYNCHRO]
            )
        }

    suspend fun sauvegarderTri(tri: Tri) {
        dataStore.edit { preferences ->
            preferences[Cles.TRI] = tri.name
        }
    }

    suspend fun sauvegarderThemeSombre(active: Boolean) {
        dataStore.edit { preferences ->
            preferences[Cles.THEME_SOMBRE] = active
        }
    }

    suspend fun sauvegarderDerniereSynchro(timestamp: Long) {
        dataStore.edit { preferences ->
            preferences[Cles.DERNIERE_SYNCHRO] = timestamp
        }
    }
}