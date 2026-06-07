package ba.etf.rma26.projekat.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ba.etf.rma26.projekat.viewmodel.KvizDetaljiViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KvizDetaljiScreen(
    idKviza: Int,
    onBack: () -> Unit,
    viewModel: KvizDetaljiViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    LaunchedEffect(idKviza) {
        viewModel.ucitajKviz(idKviza)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalji kviza") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Nazad"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            if (viewModel.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                return@Box
            }

            Column(modifier = Modifier.fillMaxSize()) {

                // Naziv kviza
                viewModel.kvizNaziv?.let {
                    Text(text = it, fontSize = 22.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                }

                // Poruka o rezultatu
                viewModel.rezultat?.let {
                    Text(
                        text = "Ukupni bodovi: $it",
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

                // Greška
                viewModel.errorMessage?.let {
                    Text(text = it, color = MaterialTheme.colorScheme.error)
                    Spacer(modifier = Modifier.height(8.dp))
                }

                // Dugme Započni kviz
                if (!viewModel.kvizZapocet) {
                    Button(
                        onClick = { viewModel.zapocniKviz(idKviza) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Započni kviz")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Lista pitanja
                if (viewModel.kvizZapocet) {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(viewModel.pitanja) { pitanje ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = pitanje.tekstPitanja,
                                        fontSize = 16.sp
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))

                                    pitanje.odgovori.forEachIndexed { index, odgovor ->
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            RadioButton(
                                                selected = viewModel.odabraniOdgovori[pitanje.id] == index,
                                                onClick = {
                                                    viewModel.postaviOdgovor(pitanje.id, index)
                                                }
                                            )
                                            Text(text = odgovor)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}