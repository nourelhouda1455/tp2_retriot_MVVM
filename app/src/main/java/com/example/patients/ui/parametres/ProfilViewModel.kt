
package com.example.patients.ui.parametres

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.patients.PatientsApplication
import com.example.patients.data.local.ProfilRepository
import com.example.patients.data.model.ProfilSoignant
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProfilViewModel(
    private val repository: ProfilRepository
) : ViewModel() {

    val profil: StateFlow<ProfilSoignant> = repository.profil
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ProfilSoignant()
        )

    init {
        viewModelScope.launch {
            repository.initialiserProfil()
        }
    }

    fun changerSpecialite(s: String) {
        viewModelScope.launch {
            repository.changerSpecialite(s)
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as PatientsApplication
                ProfilViewModel(app.container.profilRepository)
            }
        }
    }
}
