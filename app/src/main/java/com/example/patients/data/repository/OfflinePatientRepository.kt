
package com.example.patients.data.repository

import com.example.patients.data.local.PatientDao
import com.example.patients.data.local.toEntity
import com.example.patients.data.local.toPatient
import com.example.patients.data.model.Patient
import com.example.patients.data.model.PatientRequest
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class OfflinePatientRepository(
    private val apiRepository: PatientRepository,
    private val patientDao: PatientDao
) {

    fun observePatients(): Flow<List<Patient>> {
        return patientDao.observerTous().map { entities ->
            entities.map { it.toPatient() }
        }
    }

    suspend fun refresh(): Result<Unit> {
        return apiRepository.getPatients().map { patients ->
            patientDao.remplacerTout(patients.map { it.toEntity() })
        }
    }

    suspend fun createPatient(
        request: PatientRequest
    ): Result<Patient> {
        return apiRepository.createPatient(request).map { patient ->
            patientDao.upsert(patient.toEntity())
            patient
        }
    }

    suspend fun updatePatient(
        id: String,
        request: PatientRequest
    ): Result<Patient> {
        return apiRepository.updatePatient(id, request).map { patient ->
            patientDao.upsert(patient.toEntity())
            patient
        }
    }

    suspend fun deletePatient(id: String): Result<Unit> {
        return apiRepository.deletePatient(id).map {
            patientDao.supprimer(id)
        }
    }
}
