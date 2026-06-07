package ba.etf.rma26.projekat.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import ba.etf.rma26.projekat.data.models.Kviz
import ba.etf.rma26.projekat.data.models.Predmet
import ba.etf.rma26.projekat.data.models.Grupa
import ba.etf.rma26.projekat.data.repositories.KvizRepository
import ba.etf.rma26.projekat.data.repositories.PredmetIGrupaRepository
import kotlinx.coroutines.launch
import java.time.OffsetDateTime
import ba.etf.rma26.projekat.data.repositories.AccountRepository

class KvizViewModel : ViewModel() {

    var odabraniFilter by mutableStateOf("Svi moji kvizovi")

    val filteri = listOf(
        "Svi moji kvizovi",
        "Svi kvizovi",
        "Urađeni kvizovi",
        "Budući kvizovi",
        "Prošli kvizovi"
    )

    var kvizovi by mutableStateOf<List<Kviz>>(emptyList())
        private set

    var predmeti by mutableStateOf<List<Predmet>>(emptyList())
        private set

    var grupe by mutableStateOf<List<Grupa>>(emptyList())
        private set

    var odabranaGodina by mutableStateOf<Int?>(null)
    var odabraniPredmet by mutableStateOf<Predmet?>(null)
    var odabranaGrupa by mutableStateOf<Grupa?>(null)

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    init {
        viewModelScope.launch {
            AccountRepository.hash.collect {
                ucitajKvizove()
            }
        }
        ucitajPredmete()
    }

    private fun parseDate(dateStr: String): OffsetDateTime {
        return OffsetDateTime.parse(dateStr)
    }

    fun ucitajKvizove() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val svi = KvizRepository.getAll()
                kvizovi = when (odabraniFilter) {
                    "Svi moji kvizovi" -> KvizRepository.getUpisani()
                    "Svi kvizovi" -> svi
                    "Urađeni kvizovi" -> svi.filter { it.datumRada != null }
                    "Budući kvizovi" -> svi.filter {
                        parseDate(it.datumPocetka).isAfter(OffsetDateTime.now())
                    }
                    "Prošli kvizovi" -> svi.filter {
                        parseDate(it.datumKraj).isBefore(OffsetDateTime.now()) && it.datumRada == null
                    }
                    else -> KvizRepository.getUpisani()
                }
            } catch (e: Exception) {
                errorMessage = "Greška pri učitavanju kvizova: ${e.message}"
            }
            isLoading = false
        }
    }

    fun ucitajPredmete() {
        viewModelScope.launch {
            try {
                predmeti = PredmetIGrupaRepository.getPredmeti()
            } catch (e: Exception) {
                errorMessage = "Greška pri učitavanju predmeta"
            }
        }
    }

    fun ucitajGrupeZaPredmet(idPredmeta: Int) {
        viewModelScope.launch {
            try {
                grupe = PredmetIGrupaRepository.getGrupeZaPredmet(idPredmeta)
            } catch (e: Exception) {
                errorMessage = "Greška pri učitavanju grupa"
            }
        }
    }

    val predmetiZaGodinu: List<Predmet>
        get() {
            val godina = odabranaGodina ?: return emptyList()
            return predmeti.filter { it.godina == godina }
        }

    val grupeZaPredmet: List<Grupa>
        get() = grupe

    val upisEnabled: Boolean
        get() = odabranaGodina != null && odabraniPredmet != null && odabranaGrupa != null

    val filtriranKvizovi: List<Kviz>
        get() = kvizovi

    fun upisiMe() {
        val grupa = odabranaGrupa ?: return
        viewModelScope.launch {
            try {
                PredmetIGrupaRepository.upisiUGrupu(grupa.id)
                odabranaGodina = null
                odabraniPredmet = null
                odabranaGrupa = null
                grupe = emptyList()
                ucitajKvizove()
            } catch (e: Exception) {
                errorMessage = "Greška pri upisu"
            }
        }
    }

    fun getKvizStatus(kviz: Kviz): String {
        val now = OffsetDateTime.now()
        return when {
            kviz.datumRada != null -> "Plava"
            parseDate(kviz.datumPocetka).isAfter(now) -> "Žuta"
            parseDate(kviz.datumKraj).isBefore(now) && kviz.datumRada == null -> "Crvena"
            else -> "Zelena"
        }
    }
}