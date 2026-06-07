package ba.etf.rma26.projekat.data.repositories

import ba.etf.rma26.projekat.data.api.ApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiConfig {
    private var baseUrl = "http://10.0.2.2:3000/"
    private var apiKey: String? = null

    fun postaviBaseURL(baseUrl: String) {
        this.baseUrl = baseUrl
    }

    fun postaviApiKey(apiKey: String?) {
        this.apiKey = apiKey
    }

    fun getApiKey() = apiKey

    fun getService(): ApiService {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}