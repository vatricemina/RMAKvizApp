package ba.unsa.etf.kvizapp.ui.components

import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTag

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ba.unsa.etf.kvizapp.viewmodel.KvizViewModel

import androidx.compose.ui.platform.testTag

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpisForm(viewModel: KvizViewModel) {

    var godinaExpanded by remember { mutableStateOf(false) }
    var predmetExpanded by remember { mutableStateOf(false) }
    var grupaExpanded by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(8.dp)) {

        ExposedDropdownMenuBox(
            expanded = godinaExpanded,
            onExpandedChange = { godinaExpanded = !godinaExpanded },
            modifier = Modifier.testTag("odabirGodina")
        ) {
            OutlinedTextField(
                value = viewModel.odabranaGodina?.toString() ?: "Odaberi godinu",
                onValueChange = {},
                readOnly = true,
                label = { Text("Godina") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(godinaExpanded) },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = godinaExpanded,
                onDismissRequest = { godinaExpanded = false }
            ) {
                (1..5).forEach { god ->
                    DropdownMenuItem(
                        text = { Text("$god. godina") },
                        onClick = {
                            viewModel.odabranaGodina = god
                            viewModel.odabraniPredmet = null
                            viewModel.odabranaGrupa = null
                            godinaExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        ExposedDropdownMenuBox(
            expanded = predmetExpanded,
            onExpandedChange = { predmetExpanded = !predmetExpanded },
            modifier = Modifier.testTag("odabirPredmet")
        ) {
            OutlinedTextField(
                value = viewModel.odabraniPredmet?.naziv ?: "Odaberi predmet",
                onValueChange = {},
                readOnly = true,
                label = { Text("Predmet") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(predmetExpanded) },
                enabled = viewModel.odabranaGodina != null,
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = predmetExpanded,
                onDismissRequest = { predmetExpanded = false }
            ) {
                viewModel.predmetiZaGodinu.forEach { predmet ->
                    DropdownMenuItem(
                        text = { Text(predmet.naziv) },
                        onClick = {
                            viewModel.odabraniPredmet = predmet
                            viewModel.odabranaGrupa = null
                            predmetExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        ExposedDropdownMenuBox(
            expanded = grupaExpanded,
            onExpandedChange = { grupaExpanded = !grupaExpanded },
            modifier = Modifier.testTag("odabirGrupa")
        ) {
            OutlinedTextField(
                value = viewModel.odabranaGrupa?.naziv ?: "Odaberi grupu",
                onValueChange = {},
                readOnly = true,
                label = { Text("Grupa") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(grupaExpanded) },
                enabled = viewModel.odabraniPredmet != null,
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = grupaExpanded,
                onDismissRequest = { grupaExpanded = false }
            ) {
                viewModel.grupeZaPredmet.forEach { grupa ->
                    DropdownMenuItem(
                        text = { Text(grupa.naziv) },
                        onClick = {
                            viewModel.odabranaGrupa = grupa
                            grupaExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { viewModel.upisiMe() },
            enabled = viewModel.upisEnabled,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("dodajPredmetDugme")
        ) {
            Text("Upiši me")
        }
    }
}