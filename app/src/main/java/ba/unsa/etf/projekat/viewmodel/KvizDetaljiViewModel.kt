package ba.etf.rma26.projekat.viewmodel

import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ba.etf.rma26.projekat.data.models.Pitanje
import ba.etf.rma26.projekat.data.repositories.KvizRepository
import ba.etf.rma26.projekat.data.repositories.OdgovorRepository
import ba.etf.rma26.projekat.data.repositories.PitanjeKvizRepository
import ba.etf.rma26.projekat.data.repositories.TakeKvizRepository
import kotlinx.coroutines.launch

class KvizDetaljiViewModel : ViewModel() {

    var kvizNaziv by mutableStateOf<String?>(null)
    var pitanja by mutableStateOf<List<Pitanje>>(emptyList())
    var kvizZapocet by mutableStateOf(false)
    var isLoading by mutableStateOf(false)
    var errorMessage by mutableStateOf<String?>(null)
    var rezultat by mutableStateOf<Int?>(null)

    private var idKvizTaken: Int? = null
    val odabraniOdgovori = mutableStateMapOf<Int, Int>()

    fun ucitajKviz(idKviza: Int) {
        viewModelScope.launch {
            isLoading = true
            try {
                val kviz = KvizRepository.getById(idKviza)
                kvizNaziv = kviz?.naziv
            } catch (e: Exception) {
                errorMessage = "Greška pri učitavanju kviza"
            }
            isLoading = false
        }
    }

    fun zapocniKviz(idKviza: Int) {
        viewModelScope.launch {
            isLoading = true
            try {
                val taken = TakeKvizRepository.zapocniKviz(idKviza)
                if (taken != null) {
                    idKvizTaken = taken.id
                    pitanja = PitanjeKvizRepository.getPitanja(idKviza)
                    kvizZapocet = true
                } else {
                    errorMessage = "Nije moguće započeti kviz"
                }
            } catch (e: Exception) {
                errorMessage = "Greška pri započinjanju kviza"
            }
            isLoading = false
        }
    }

    fun postaviOdgovor(idPitanje: Int, odgovor: Int) {
        val takenId = idKvizTaken ?: return
        odabraniOdgovori[idPitanje] = odgovor
        viewModelScope.launch {
            try {
                val bodovi = OdgovorRepository.postaviOdgovorKviz(takenId, idPitanje, odgovor)
                if (bodovi >= 0) {
                    rezultat = bodovi
                } else {
                    errorMessage = "Greška pri slanju odgovora"
                }
            } catch (e: Exception) {
                errorMessage = "Greška pri slanju odgovora"
            }
        }
    }
}