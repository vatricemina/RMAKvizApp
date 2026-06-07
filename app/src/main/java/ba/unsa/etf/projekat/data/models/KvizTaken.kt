package ba.etf.rma26.projekat.data.models

data class KvizTaken(
    val id: Int,
    val idKviza: Int,
    val hash: String,
    val bodovi: Float?
)