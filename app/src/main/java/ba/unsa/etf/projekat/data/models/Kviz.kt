package ba.etf.rma26.projekat.data.models

data class Kviz(
    val id: Int,
    val naziv: String,
    val idGrupe: Int,
    val datumPocetka: String,
    val datumKraj: String,
    val datumRada: String?,
    val trajanje: Int,
    val osvojeniBodovi: Float?,
    val nazivPredmeta: String? = null,
    val nazivGrupe: String? = null
)