
package com.example.patients.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface PatientDao {

    @Query("SELECT * FROM patients")
    fun observerTous(): Flow<List<PatientEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTous(patients: List<PatientEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(patient: PatientEntity)

    @Query("DELETE FROM patients WHERE id = :id")
    suspend fun supprimer(id: String)

    @Query("DELETE FROM patients")
    suspend fun toutSupprimer()

    @Transaction
    suspend fun remplacerTout(patients: List<PatientEntity>) {
        toutSupprimer()
        upsertTous(patients)
    }
}
