package com.example.teqgastos.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL_BACKEND = "http://10.0.2.2:8080/api/"
    private const val BASE_URL_MINDICADOR = "https://mindicador.cl/"

    val backendApi: TeqGastosApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL_BACKEND)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TeqGastosApiService::class.java)
    }

    val mindicadorApi: MindicadorApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL_MINDICADOR)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MindicadorApiService::class.java)
    }
}