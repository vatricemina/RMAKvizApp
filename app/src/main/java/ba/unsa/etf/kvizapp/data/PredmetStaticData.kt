package ba.unsa.etf.kvizapp.data
import ba.unsa.etf.kvizapp.model.Predmet

object PredmetStaticData {

    private val sviPredmeti = listOf(
        Predmet("RMA", 2),
        Predmet("DM", 2),
        Predmet("IM", 1),
        Predmet("OS", 1)
    )

    // Korisnik je upisan na RMA od početka
    private val upisaniPredmeti = mutableListOf(
        Predmet("RMA", 2)
    )

    fun getAll(): List<Predmet> = sviPredmeti

    fun getUpisani(): List<Predmet> = upisaniPredmeti.toList()

    // Ažurira stanje pri upisu
    fun upisi(predmet: Predmet) {
        if (!upisaniPredmeti.contains(predmet)) {
            upisaniPredmeti.add(predmet)
        }
    }
}