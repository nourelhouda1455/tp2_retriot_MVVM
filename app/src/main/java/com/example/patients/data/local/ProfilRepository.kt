
package com.example.patients.data.local

import androidx.datastore.core.DataStore
import com.example.patients.data.model.ProfilSoignant
import kotlinx.coroutines.flow.Flow

class ProfilRepository(
    private val dataStore: DataStore<ProfilSoignant>
) {
    val profil: Flow<ProfilSoignant> = dataStore.data

    suspend fun initialiserProfil() {
        dataStore.updateData { profilActuel ->
            if (profilActuel.nom.isBlank()) {
                profilActuel.copy(nom = "Yosri")
            } else {
                profilActuel
            }
        }
    }

    suspend fun changerSpecialite(s: String) {
        dataStore.updateData { profilActuel ->
            profilActuel.copy(specialite = s)
        }
    }
}
