
package com.example.patients.ui.patients

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.patients.PatientsApplication
import com.example.patients.data.local.Tri
import com.example.patients.data.local.UserPreferencesRepository
import com.example.patients.data.model.Patient
import com.example.patients.data.model.PatientRequest
import com.example.patients.data.repository.OfflinePatientRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class PatientViewModel(
    private val repository: OfflinePatientRepository,
    private val preferencesRepository: UserPreferencesRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<PatientsUiState>(PatientsUiState.Loading)
    val uiState: StateFlow<PatientsUiState> = _uiState.asStateFlow()

    private val _selectedStatut = MutableStateFlow<String?>(null)
    val selectedStatut: StateFlow<String?> = _selectedStatut.asStateFlow()

    private val _messages = MutableSharedFlow<String>()
    val messages: SharedFlow<String> = _messages.asSharedFlow()

    private val _horsLigne = MutableStateFlow(false)

    init {
        // Observe Room, preferences, filter and connection status.
        viewModelScope.launch {
            combine(
                repository.observePatients(),
                preferencesRepository.parametres,
                _selectedStatut,
                _horsLigne
            ) { patients, parametres, statut, horsLigne ->

                val patientsFiltres = statut?.let { selected ->
                    patients.filter {
                        it.statut.equals(selected, ignoreCase = true)
                    }
                } ?: patients

                val patientsTries = when (parametres.tri) {
                    Tri.NOM -> patientsFiltres.sortedWith(
                        compareBy<Patient> { it.nom.trim().lowercase() }
                            .thenBy { it.prenom.trim().lowercase() }
                    )

                    Tri.AGE -> patientsFiltres.sortedWith(
                        compareBy<Patient> { it.age ?: Int.MAX_VALUE }
                            .thenBy { it.nom.trim().lowercase() }
                    )
                }

                PatientsUiState.Success(
                    patients = patientsTries,
                    horsLigne = horsLigne,
                    derniereSynchro = parametres.derniereSynchro
                )
            }.collect { state ->
                _uiState.value = state
            }
        }

        // Fetch the latest data when the ViewModel starts.
        loadPatients()
    }

    fun loadPatients() {
        viewModelScope.launch {
            repository.refresh()
                .onSuccess {
                    _horsLigne.value = false

                    preferencesRepository.sauvegarderDerniereSynchro(
                        System.currentTimeMillis()
                    )
                }
                .onFailure {
                    _horsLigne.value = true
                }
        }
    }

    fun setStatutFilter(statut: String?) {
        _selectedStatut.value = statut
    }

    fun addPatient(request: PatientRequest) {
        viewModelScope.launch {
            repository.createPatient(request)
                .onSuccess { patient ->
                    _messages.emit(
                        "${patient.prenom} ${patient.nom} ajouté"
                    )
                }
                .onFailure { e ->
                    _messages.emit(e.message ?: "Ajout impossible")
                }
        }
    }

    fun updatePatient(id: String, request: PatientRequest) {
        viewModelScope.launch {
            repository.updatePatient(id, request)
                .onSuccess { patient ->
                    _messages.emit(
                        "${patient.prenom} ${patient.nom} modifié"
                    )
                }
                .onFailure { e ->
                    _messages.emit(e.message ?: "Modification impossible")
                }
        }
    }

    fun deletePatient(patient: Patient) {
        viewModelScope.launch {
            repository.deletePatient(patient.id)
                .onSuccess {
                    _messages.emit(
                        "${patient.prenom} ${patient.nom} supprimé"
                    )
                }
                .onFailure { e ->
                    _messages.emit(e.message ?: "Suppression impossible")
                }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as PatientsApplication

                PatientViewModel(
                    repository = app.container.offlinePatientRepository,
                    preferencesRepository = app.container.userPreferencesRepository
                )
            }
        }
    }
}
