package ba.unsa.etf.kvizapp.data

import ba.unsa.etf.kvizapp.model.Kviz
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.Date

object KvizStaticData {

    // Referentno vrijeme sistema (fiksirano zbog testiranja)
    // Postavljeno na 10.04.2021 u 12:00
    private val referentnoVrijeme = LocalDateTime.of(2021, 4, 10, 12, 0)

    // ---- MOCK KVIZOVI ----

    // Kvizovi za predmet na kojem je korisnik VEĆ upisan (RMA)
    // Svaki tip statusa mora biti pokriven
    private val kvizRMA_plavi = Kviz(
        naziv = "Kviz 1",
        nazivPredmeta = "RMA",
        datumPocetak = LocalDateTime.of(2021, 3, 1, 10, 0),
        datumKraj = LocalDateTime.of(2021, 3, 1, 10, 30),
        datumRada = LocalDateTime.of(2021, 3, 1, 10, 5),
        trajanje = 30,
        nazivGrupe = "G1",
        osvojeniBodovi = 8.5f
    )

    private val kvizRMA_zeleni = Kviz(
        naziv = "Kviz 2",
        nazivPredmeta = "RMA",
        datumPocetak = LocalDateTime.of(2021, 4, 10, 10, 0),
        datumKraj = LocalDateTime.of(2021, 4, 10, 14, 0),
        datumRada = null, // ZELENA - aktivan, nije urađen
        trajanje = 30,
        nazivGrupe = "G1",
        osvojeniBodovi = null
    )

    private val kvizRMA_zuti = Kviz(
        naziv = "Kviz 3",
        nazivPredmeta = "RMA",
        datumPocetak = LocalDateTime.of(2021, 5, 1, 10, 0),
        datumKraj = LocalDateTime.of(2021, 5, 1, 10, 30),
        datumRada = null,
        trajanje = 30,
        nazivGrupe = "G1",
        osvojeniBodovi = null
    )

    private val kvizRMA_crveni = Kviz(
        naziv = "Kviz 0",
        nazivPredmeta = "RMA",
        datumPocetak = LocalDateTime.of(2021, 2, 1, 10, 0),
        datumKraj = LocalDateTime.of(2021, 2, 1, 10, 30),
        datumRada = null,
        trajanje = 30,
        nazivGrupe = "G1",
        osvojeniBodovi = null
    )

    // Kvizovi za predmete na kojima korisnik NIJE upisan (3 predmeta)
    private val kvizDM_1 = Kviz(
        naziv = "Kviz 1",
        nazivPredmeta = "DM",
        datumPocetak = LocalDateTime.of(2021, 3, 10, 9, 0),
        datumKraj = LocalDateTime.of(2021, 3, 10, 9, 30),
        datumRada = null,
        trajanje = 30,
        nazivGrupe = "DM-G1",
        osvojeniBodovi = null
    )

    private val kvizDM_2 = Kviz(
        naziv = "Kviz 2",
        nazivPredmeta = "DM",
        datumPocetak = LocalDateTime.of(2021, 5, 10, 9, 0),
        datumKraj = LocalDateTime.of(2021, 5, 10, 9, 30),
        datumRada = null,
        trajanje = 30,
        nazivGrupe = "DM-G2",
        osvojeniBodovi = null
    )

    private val kvizIM_1 = Kviz(
        naziv = "Kviz 1",
        nazivPredmeta = "IM",
        datumPocetak = LocalDateTime.of(2021, 5, 10, 11, 0),
        datumKraj = LocalDateTime.of(2021, 5, 10, 11, 30),
        datumRada = null,
        trajanje = 30,
        nazivGrupe = "IM-G1",
        osvojeniBodovi = null
    )

    private val kvizIM_2 = Kviz(
        naziv = "Kviz 2",
        nazivPredmeta = "IM",
        datumPocetak = LocalDateTime.of(2021, 6, 10, 11, 0),
        datumKraj = LocalDateTime.of(2021, 6, 10, 11, 30),
        datumRada = null,
        trajanje = 30,
        nazivGrupe = "IM-G2",
        osvojeniBodovi = null
    )

    private val kvizOS_1 = Kviz(
        naziv = "Kviz 1",
        nazivPredmeta = "OS",
        datumPocetak = LocalDateTime.of(2021, 3, 15, 8, 0),
        datumKraj = LocalDateTime.of(2021, 3, 15, 8, 30),
        datumRada = null,
        trajanje = 30,
        nazivGrupe = "OS-G1",
        osvojeniBodovi = null
    )

    private val kvizOS_2 = Kviz(
        naziv = "Kviz 2",
        nazivPredmeta = "OS",
        datumPocetak = LocalDateTime.of(2021, 6, 15, 8, 0),
        datumKraj = LocalDateTime.of(2021, 6, 15, 8, 30),
        datumRada = null,
        trajanje = 30,
        nazivGrupe = "OS-G2",
        osvojeniBodovi = null
    )

    // Svi kvizovi u sistemu
    private val sviKvizovi = mutableListOf(
        kvizRMA_plavi, kvizRMA_zeleni, kvizRMA_zuti, kvizRMA_crveni,
        kvizDM_1, kvizDM_2,
        kvizIM_1, kvizIM_2,
        kvizOS_1, kvizOS_2
    )


    fun getUpisani(): List<Kviz> {
        val upisaniPredmeti = PredmetStaticData.getUpisani().map { it.naziv }
        return sviKvizovi.filter { it.nazivPredmeta in upisaniPredmeti }
            .sortedBy { it.datumPocetak }
    }

    fun getAll(): List<Kviz> = sviKvizovi.sortedBy { it.datumPocetak }

    fun getDone(): List<Kviz> =
        getUpisani().filter { it.datumRada != null }

    fun getFuture(): List<Kviz> =
        getUpisani().filter { it.datumPocetak.isAfter(referentnoVrijeme) }

    fun getNotTaken(): List<Kviz> =
        getUpisani().filter {
            it.datumKraj.isBefore(referentnoVrijeme) && it.datumRada == null
        }
    fun getReferentDate(): LocalDate {
        return LocalDate.of(2021, 4, 10)
    }
    fun getReferentnoVrijeme(): LocalDateTime {
        return LocalDateTime.of(2021, 4, 10, 12, 0)
    }
}