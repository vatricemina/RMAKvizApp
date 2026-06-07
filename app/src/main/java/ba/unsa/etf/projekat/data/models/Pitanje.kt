package ba.etf.rma26.projekat.data.models

data class Pitanje(
    val id: Int,
    val idKviza: Int,
    val tekstPitanja: String,
    val odgovori: List<String>
)