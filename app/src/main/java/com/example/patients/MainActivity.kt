
package com.example.patients

import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.patients.data.model.Patient
import com.example.patients.ui.consultations.ConsultationsScreen
import com.example.patients.ui.parametres.ParametresScreen
import com.example.patients.ui.parametres.ParametresViewModel
import com.example.patients.ui.patients.PatientsScreen
import com.example.patients.ui.theme.PatientsTheme

class MainActivity : ComponentActivity() {

    private val localNetworkPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) {
            showApp()
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val permission = "android.permission.ACCESS_LOCAL_NETWORK"

        if (
            Build.VERSION.SDK_INT >= 37 &&
            checkSelfPermission(permission) != PackageManager.PERMISSION_GRANTED
        ) {
            localNetworkPermissionLauncher.launch(permission)
        } else {
            showApp()
        }
    }

    private fun showApp() {
        enableEdgeToEdge()

        setContent {
            val parametresViewModel: ParametresViewModel = viewModel(
                factory = ParametresViewModel.Factory
            )

            val parametres by parametresViewModel.parametres.collectAsStateWithLifecycle()

            PatientsTheme(darkTheme = parametres.themeSombre) {
                var selectedPatientForConsultations by remember {
                    mutableStateOf<Patient?>(null)
                }

                var selectedTab by remember {
                    mutableStateOf("patients")
                }

                if (selectedPatientForConsultations != null) {
                    val patient = selectedPatientForConsultations!!

                    ConsultationsScreen(
                        patientId = patient.id,
                        patientNom = "${patient.prenom} ${patient.nom}",
                        onBack = {
                            selectedPatientForConsultations = null
                        }
                    )
                } else {
                    Scaffold(
                        bottomBar = {
                            NavigationBar {
                                NavigationBarItem(
                                    selected = selectedTab == "patients",
                                    onClick = { selectedTab = "patients" },
                                    icon = {
                                        Icon(
                                            Icons.Default.Person,
                                            contentDescription = "Patients"
                                        )
                                    },
                                    label = { Text("Patients") }
                                )

                                NavigationBarItem(
                                    selected = selectedTab == "settings",
                                    onClick = { selectedTab = "settings" },
                                    icon = {
                                        Icon(
                                            Icons.Default.Settings,
                                            contentDescription = "Paramètres"
                                        )
                                    },
                                    label = { Text("Paramètres") }
                                )
                            }
                        }
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier.padding(innerPadding)
                        ) {
                            when (selectedTab) {
                                "patients" -> PatientsScreen(
                                    onNavigateToConsultations = { patient ->
                                        selectedPatientForConsultations = patient
                                    }
                                )

                                "settings" -> ParametresScreen(
                                    viewModel = parametresViewModel
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
