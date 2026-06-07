package ba.etf.rma26.projekat.data.repositories

import ba.etf.rma26.projekat.data.repositories.ApiConfig
import ba.etf.rma26.projekat.data.api.OdgovorRequest
import ba.etf.rma26.projekat.data.models.Odgovor

object OdgovorRepository {
    suspend fun getOdgovoriKviz(idKviza: Int): List<Odgovor> {
        return try {
            val hash = AccountRepository.getHash()
            ApiConfig.getService().getOdgovoriKviz(hash, idKviza)
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun postaviOdgovorKviz(idKvizTaken: Int, idPitanje: Int, odgovor: Int): Int {
        return try {
            val hash = AccountRepository.getHash()
            ApiConfig.getService().postaviOdgovor(
                hash,
                idKvizTaken,
                OdgovorRequest(idPitanje, odgovor),
                ApiConfig.getApiKey()
            )
        } catch (e: Exception) {
            -1
        }
    }
}