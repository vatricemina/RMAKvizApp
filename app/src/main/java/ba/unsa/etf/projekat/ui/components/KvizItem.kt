package ba.etf.rma26.projekat.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ba.etf.rma26.projekat.R
import ba.etf.rma26.projekat.data.models.Kviz
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter

@Composable
fun KvizItem(kviz: Kviz, status: String, onClick: () -> Unit) {

    val (drawableId, opis) = when (status) {
        "Plava"  -> Pair(R.drawable.plava,  "Plava")
        "Zelena" -> Pair(R.drawable.zelena, "Zelena")
        "Žuta"   -> Pair(R.drawable.zuta,   "Žuta")
        else     -> Pair(R.drawable.crvena, "Crvena")
    }

    val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")
    val prikazaniDatum = try {
        when (status) {
            "Plava"  -> kviz.datumRada?.let { OffsetDateTime.parse(it).format(formatter) } ?: ""
            "Žuta"   -> OffsetDateTime.parse(kviz.datumPocetka).format(formatter)
            else     -> OffsetDateTime.parse(kviz.datumKraj).format(formatter)
        }
    } catch (e: Exception) { "" }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .testTag("kviz_item_${kviz.naziv}")
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                kviz.nazivPredmeta?.let { Text(text = it, fontSize = 18.sp) }
                Text(text = kviz.naziv)
                Text(text = prikazaniDatum)
                Text(text = "${kviz.trajanje} min")
                kviz.osvojeniBodovi?.let { Text(text = it.toString()) }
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