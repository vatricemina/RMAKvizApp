package ba.unsa.etf.kvizapp.data
import ba.unsa.etf.kvizapp.model.Grupa

object GrupaStaticData {

    private val grupe = listOf(
        Grupa("G1", "RMA"),
        Grupa("G2", "RMA"),
        Grupa("DM-G1", "DM"),
        Grupa("DM-G2", "DM"),
        Grupa("IM-G1", "IM"),
        Grupa("IM-G2", "IM"),
        Grupa("OS-G1", "OS"),
        Grupa("OS-G2", "OS")
    )

    fun getGrupaFromPredmet(nazivPredmeta: String): List<Grupa> =
        grupe.filter { it.nazivPredmeta == nazivPredmeta }
}