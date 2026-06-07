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
import androidx.compose.ui.platform.testTag
import ba.etf.rma26.projekat.ui.components.KvizItem
import ba.etf.rma26.projekat.viewmodel.KvizViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KvizoviScreen(
    viewModel: KvizViewModel,
    onBack: () -> Unit,
    onKvizClick: (Int) -> Unit
) {
    LaunchedEffect(viewModel.odabraniFilter) {
        viewModel.ucitajKvizove()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = viewModel.odabraniFilter) },
                navigationIcon = {
                    IconButton(onClick = { onBack() }) {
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
        ) {
            if (viewModel.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("listaKvizova")
                ) {
                    items(viewModel.filtriranKvizovi) { kviz ->
                        KvizItem(
                            kviz = kviz,
                            status = viewModel.getKvizStatus(kviz),
                            onClick = { onKvizClick(kviz.id) }
                        )
                    }
                }
            }

            viewModel.errorMessage?.let {
                Text(
                    text = it,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}