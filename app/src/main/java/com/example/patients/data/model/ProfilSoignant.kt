package com.example.patients.data.model

import kotlinx.serialization.Serializable

@Serializable
data class ProfilSoignant(
    val nom: String = "",
    val specialite: String = "",
    val numeroOrdre: String = ""
)
