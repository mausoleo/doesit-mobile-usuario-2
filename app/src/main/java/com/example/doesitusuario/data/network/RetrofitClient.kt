package com.example.doesitusuario.data.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // IMPORTANTE: A URL deve terminar com /
    private const val BASE_URL = "https://doesit-tcc.free.beeceptor.com/"

    // motor do Retrofit primeiro
    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // serviço que as telas vão usar
    val apiService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}