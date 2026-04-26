package ba.unsa.etf.kvizapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import ba.unsa.etf.kvizapp.data.GrupaStaticData
import ba.unsa.etf.kvizapp.data.KvizStaticData
import ba.unsa.etf.kvizapp.data.PredmetStaticData
import ba.unsa.etf.kvizapp.model.Kviz
import ba.unsa.etf.kvizapp.model.Predmet
import ba.unsa.etf.kvizapp.model.Grupa

class KvizViewModel : ViewModel() {

    var odabraniFilter by mutableStateOf("Svi moji kvizovi")


    val filteri = listOf(
        "Svi moji kvizovi",
        "Svi kvizovi",
        "Urađeni kvizovi",
        "Budući kvizovi",
        "Prošli kvizovi"
    )

    var upisCounter by mutableStateOf(0)
        private set

    val filtriranKvizovi: List<Kviz>
        get() {
            upisCounter
            return when (odabraniFilter) {
                "Svi moji kvizovi" -> KvizStaticData.getUpisani()
                "Svi kvizovi"      -> KvizStaticData.getAll()
                "Urađeni kvizovi"  -> KvizStaticData.getDone()
                "Budući kvizovi"   -> KvizStaticData.getFuture()
                "Prošli kvizovi"   -> KvizStaticData.getNotTaken()
                else               -> KvizStaticData.getUpisani()
            }
        }

    var odabranaGodina by mutableStateOf<Int?>(null)
    var odabraniPredmet by mutableStateOf<Predmet?>(null)
    var odabranaGrupa by mutableStateOf<Grupa?>(null)

    val predmetiZaGodinu: List<Predmet>
        get() {
            val godina = odabranaGodina ?: return emptyList()
            val upisani = PredmetStaticData.getUpisani().map { it.naziv }
            return PredmetStaticData.getAll()
                .filter { it.godina == godina && it.naziv !in upisani }
        }

    val grupeZaPredmet: List<Grupa>
        get() {
            val predmet = odabraniPredmet ?: return emptyList()
            return GrupaStaticData.getGrupaFromPredmet(predmet.naziv)
        }

    val upisEnabled: Boolean
        get() = odabranaGodina != null && odabraniPredmet != null && odabranaGrupa != null

    fun upisiMe() {
        odabraniPredmet?.let {
            PredmetStaticData.upisi(it)

            odabranaGodina = null
            odabraniPredmet = null
            odabranaGrupa = null
            upisCounter++
        }
    }


    fun getKvizStatus(kviz: Kviz): String {
        val ref = KvizStaticData.getReferentnoVrijeme()
        return when {
            kviz.datumRada != null -> "Plava"
            kviz.datumPocetak.isAfter(ref) -> "Žuta"
            kviz.datumKraj.isBefore(ref) && kviz.datumRada == null -> "Crvena"
            else -> "Zelena"
        }
    }
}