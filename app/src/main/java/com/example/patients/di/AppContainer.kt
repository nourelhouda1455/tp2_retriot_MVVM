
package com.example.patients.di

import android.content.Context
import androidx.room.Room
import com.example.patients.data.local.AppDatabase
import com.example.patients.data.local.ProfilRepository
import com.example.patients.data.local.UserPreferencesRepository
import com.example.patients.data.local.dataStore
import com.example.patients.data.local.profilDataStore
import com.example.patients.data.remote.PatientApi
import com.example.patients.data.repository.OfflinePatientRepository
import com.example.patients.data.repository.PatientRepository
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.util.concurrent.TimeUnit

private const val BASE_URL = "http://192.168.1.19:5000/api/"

class AppContainer(context: Context) {

    private val json = Json {
        ignoreUnknownKeys = true
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(
            HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }
        )
        .connectTimeout(10, TimeUnit.SECONDS)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(
            json.asConverterFactory("application/json".toMediaType())
        )
        .build()

    private val patientApi: PatientApi =
        retrofit.create(PatientApi::class.java)

    val patientRepository = PatientRepository(patientApi, json)

    val userPreferencesRepository = UserPreferencesRepository(
        context.dataStore
    )

    val profilRepository = ProfilRepository(
        context.profilDataStore
    )

    private val database: AppDatabase by lazy {
        Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "patients_database"
        ).build()
    }

    val patientDao by lazy {
        database.patientDao()
    }

    val offlinePatientRepository by lazy {
        OfflinePatientRepository(
            patientRepository,
            patientDao
        )
    }
}
