
package com.example.patients.ui.parametres

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.patients.data.local.Tri
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ParametresScreen(
    viewModel: ParametresViewModel = viewModel(
        factory = ParametresViewModel.Factory
    ),
    profilViewModel: ProfilViewModel = viewModel(
        factory = ProfilViewModel.Factory
    )
) {
    val parametres by viewModel.parametres.collectAsStateWithLifecycle()
    val profil by profilViewModel.profil.collectAsStateWithLifecycle()

    var specialite by remember(profil.specialite) {
        mutableStateOf(profil.specialite)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Paramètres") }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Profil du soignant",
                style = MaterialTheme.typography.titleLarge
            )

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Dr ${profil.nom} — ${profil.specialite}",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "Numéro d'ordre : ${profil.numeroOrdre}"
                    )

                    OutlinedTextField(
                        value = specialite,
                        onValueChange = { specialite = it },
                        label = { Text("Spécialité") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    androidx.compose.material3.Button(
                        onClick = {
                            profilViewModel.changerSpecialite(specialite)
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Enregistrer la spécialité")
                    }
                }
            }

            Text(
                text = "Préférences",
                style = MaterialTheme.typography.titleLarge
            )

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Trier les patients",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = parametres.tri == Tri.NOM,
                            onClick = {
                                viewModel.choisirTri(Tri.NOM)
                            },
                            label = { Text("Par nom") }
                        )

                        FilterChip(
                            selected = parametres.tri == Tri.AGE,
                            onClick = {
                                viewModel.choisirTri(Tri.AGE)
                            },
                            label = { Text("Par âge") }
                        )
                    }
                }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Thème sombre",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text("Activer le thème sombre")
                    }

                    Switch(
                        checked = parametres.themeSombre,
                        onCheckedChange = {
                            viewModel.changerThemeSombre(it)
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Dernière synchronisation",
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = parametres.derniereSynchro?.let {
                    java.text.DateFormat.getDateTimeInstance()
                        .format(java.util.Date(it))
                } ?: "Aucune synchronisation"
            )
        }
    }
}
