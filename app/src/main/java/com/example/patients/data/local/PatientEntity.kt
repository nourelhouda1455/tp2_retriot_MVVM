package com.example.patients.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.patients.data.model.Patient

@Entity(tableName = "patients")
data class PatientEntity(
    @PrimaryKey
    val id: String,
    val nom: String,
    val prenom: String,
    val age: Int? = null,
    val telephone: String? = null,
    val medecin: String? = null,
    val statut: String = "Actif"
)

fun Patient.toEntity(): PatientEntity {
    return PatientEntity(
        id = id,
        nom = nom,
        prenom = prenom,
        age = age,
        telephone = telephone,
        medecin = medecin,
        statut = statut
    )
}

fun PatientEntity.toPatient(): Patient {
    return Patient(
        id = id,
        nom = nom,
        prenom = prenom,
        age = age,
        telephone = telephone,
        medecin = medecin,
        statut = statut
    )
}
