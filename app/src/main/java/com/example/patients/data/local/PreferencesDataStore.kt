package com.example.patients.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.DataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.datastore.dataStore
import com.example.patients.data.model.ProfilSoignant

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = "parametres"
)

val Context.profilDataStore: DataStore<ProfilSoignant> by dataStore(
    fileName = "profil.json",
    serializer = ProfilSerializer
)

enum class Tri {
    NOM,
    AGE
}

object Cles {
    val TRI = stringPreferencesKey("tri")
    val THEME_SOMBRE = booleanPreferencesKey("theme_sombre")
    val DERNIERE_SYNCHRO = longPreferencesKey("derniere_synchro")
}

data class Parametres(
    val tri: Tri = Tri.NOM,
    val themeSombre: Boolean = false,
    val derniereSynchro: Long? = null
)