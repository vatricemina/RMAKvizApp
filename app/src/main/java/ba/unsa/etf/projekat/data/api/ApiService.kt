package ba.etf.rma26.projekat.data.api

import ba.etf.rma26.projekat.data.models.*
import retrofit2.http.*

interface ApiService {

    @GET("predmet")
    suspend fun getPredmeti(): List<Predmet>

    @GET("grupa")
    suspend fun getGrupe(): List<Grupa>

    @GET("predmet/{id}/grupa")
    suspend fun getGrupeZaPredmet(@Path("id") id: Int): List<Grupa>

    @POST("student/{hash}/grupa/{id}")
    suspend fun upisiUGrupu(
        @Path("hash") hash: String,
        @Path("id") id: Int,
        @Header("X-API-Key") apiKey: String? = null
    ): Any

    @GET("student/{hash}/grupa")
    suspend fun getUpisaneGrupe(@Path("hash") hash: String): List<Grupa>

    @GET("kviz")
    suspend fun getKvizovi(): List<Kviz>

    @GET("kviz/{id}")
    suspend fun getKvizById(@Path("id") id: Int): Kviz

    @GET("student/{hash}/kviz")
    suspend fun getUpisaniKvizovi(@Path("hash") hash: String): List<Kviz>

    @GET("kviz/{id}/pitanja")
    suspend fun getPitanja(@Path("id") idKviza: Int): List<Pitanje>

    @POST("student/{hash}/kviz/{id}")
    suspend fun zapocniKviz(
        @Path("hash") hash: String,
        @Path("id") id: Int,
        @Header("X-API-Key") apiKey: String? = null
    ): KvizTaken

    @GET("student/{hash}/kviztaken")
    suspend fun getPocetiKvizovi(@Path("hash") hash: String): List<KvizTaken>

    @GET("student/{hash}/kviz/{id}/odgovori")
    suspend fun getOdgovoriKviz(
        @Path("hash") hash: String,
        @Path("id") idKviza: Int
    ): List<Odgovor>

    @POST("student/{hash}/kviztaken/{id}/odgovor")
    suspend fun postaviOdgovor(
        @Path("hash") hash: String,
        @Path("id") idKvizTaken: Int,
        @Body body: OdgovorRequest,
        @Header("X-API-Key") apiKey: String? = null
    ): Int
}

data class OdgovorRequest(
    val idPitanje: Int,
    val odgovor: Int
)

data class OdgovorResponse(
    val osvojenBodovi: Int
)