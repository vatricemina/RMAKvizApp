package ba.etf.rma26.projekat.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ba.etf.rma26.projekat.ui.components.UpisForm
import ba.etf.rma26.projekat.viewmodel.KvizViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterScreen(
    viewModel: KvizViewModel,
    onNavigateToKvizovi: () -> Unit
) {
    var filterExpanded by remember { mutableStateOf(false) }
    LaunchedEffect(viewModel.odabraniFilter) {
        viewModel.ucitajKvizove()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        UpisForm(viewModel = viewModel)

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Filteri",
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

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
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(filterExpanded)
                },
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

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Pronađeno je ${viewModel.filtriranKvizovi.size} kvizova",
            modifier = Modifier.testTag("brojKvizova")
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { onNavigateToKvizovi() },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("prikaziKvizoveDugme")
        ) {
            Text("Prikaži kvizove")
        }
    }
}