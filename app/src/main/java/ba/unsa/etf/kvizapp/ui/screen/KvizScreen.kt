package ba.unsa.etf.kvizapp.ui.screen

import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTag

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import ba.unsa.etf.kvizapp.ui.components.KvizItem
import ba.unsa.etf.kvizapp.ui.components.UpisForm
import ba.unsa.etf.kvizapp.viewmodel.KvizViewModel

import androidx.compose.ui.platform.testTag

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KvizScreen(viewModel: KvizViewModel = viewModel()) {

    var filterExpanded by remember { mutableStateOf(false) }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(8.dp)
    ) {

        UpisForm(viewModel = viewModel)

        Spacer(modifier = Modifier.height(12.dp))

        ExposedDropdownMenuBox(
            expanded = filterExpanded,
            onExpandedChange = { filterExpanded = !filterExpanded },
            modifier = Modifier.testTag("filterKvizova")
        ) {
            OutlinedTextField(
                value = viewModel.odabraniFilter,
                onValueChange = {},
                readOnly = true,
                label = { Text("Filter") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(filterExpanded) },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = filterExpanded,
                onDismissRequest = { filterExpanded = false }
            ) {
                viewModel.filteri.forEach { filter ->
                    DropdownMenuItem(
                        text = { Text(filter) },
                        onClick = {
                            viewModel.odabraniFilter = filter
                            filterExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("listaKvizova")
        ) {
            items(viewModel.filtriranKvizovi) { kviz ->
                KvizItem(
                    kviz = kviz,
                    status = viewModel.getKvizStatus(kviz)
                )
            }
        }
    }
}