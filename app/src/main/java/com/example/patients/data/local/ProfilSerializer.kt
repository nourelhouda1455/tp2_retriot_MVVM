package com.example.patients.data.local

import androidx.datastore.core.CorruptionException
import androidx.datastore.core.Serializer
import com.example.patients.data.model.ProfilSoignant
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import java.io.InputStream
import java.io.OutputStream

object ProfilSerializer : Serializer<ProfilSoignant> {

    override val defaultValue: ProfilSoignant = ProfilSoignant()

    override suspend fun readFrom(input: InputStream): ProfilSoignant {
        return try {
            Json.decodeFromString(
                ProfilSoignant.serializer(),
                input.readBytes().decodeToString()
            )
        } catch (exception: SerializationException) {
            throw CorruptionException("Impossible de lire le profil.", exception)
        }
    }

    override suspend fun writeTo(
        t: ProfilSoignant,
        output: OutputStream
    ) {
        output.write(
            Json.encodeToString(
                ProfilSoignant.serializer(),
                t
            ).encodeToByteArray()
        )
    }
}
