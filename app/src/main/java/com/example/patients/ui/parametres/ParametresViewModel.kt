package com.example.patients.ui.parametres

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.patients.PatientsApplication
import com.example.patients.data.local.Parametres
import com.example.patients.data.local.Tri
import com.example.patients.data.local.UserPreferencesRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ParametresViewModel(
    private val repository: UserPreferencesRepository
) : ViewModel() {

    val parametres: StateFlow<Parametres> = repository.parametres
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = Parametres()
        )

    fun choisirTri(tri: Tri) {
        viewModelScope.launch {
            repository.sauvegarderTri(tri)
        }
    }

    fun changerThemeSombre(active: Boolean) {
        viewModelScope.launch {
            repository.sauvegarderThemeSombre(active)
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as PatientsApplication
                ParametresViewModel(app.container.userPreferencesRepository)
            }
        }
    }
}