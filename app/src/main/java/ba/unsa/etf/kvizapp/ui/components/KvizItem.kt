package ba.unsa.etf.kvizapp.ui.components

import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTag

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ba.unsa.etf.kvizapp.R
import ba.unsa.etf.kvizapp.model.Kviz
import java.time.format.DateTimeFormatter

import androidx.compose.ui.platform.testTag

@Composable
fun KvizItem(kviz: Kviz, status: String) {

    val (drawableId, opis) = when (status) {
        "Plava"  -> Pair(R.drawable.plava,  "Plava")
        "Zelena" -> Pair(R.drawable.zelena, "Zelena")
        "Žuta"   -> Pair(R.drawable.zuta,   "Žuta")
        else     -> Pair(R.drawable.crvena, "Crvena")
    }

    val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")
    val prikazaniDatum = when (status) {
        "Plava"  -> kviz.datumRada?.format(formatter) ?: ""
        "Žuta"   -> kviz.datumPocetak.format(formatter)
        else     -> kviz.datumKraj.format(formatter) // Zelena i Crvena
    }

    Card(
        Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .testTag("kviz_item_${kviz.naziv}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = kviz.nazivPredmeta, fontSize = 18.sp)
                Text(text = kviz.naziv)
                Text(text = prikazaniDatum)
                Text(text = "${kviz.trajanje} min")
                kviz.osvojeniBodovi?.let {
                    Text(text = it.toString())
                }
            }

            Image(
                painter = painterResource(id = drawableId),
                contentDescription = opis,
                modifier = Modifier
                    .size(24.dp)
                    .testTag("kviz_status_icon")
            )
        }
    }
}
