package com.jefferson.week7.soal2.container

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.jefferson.week7.soal2.dto.ApiService

object RetrofitInstance {
    private const val BASE_URL = "https://www.theaudiodb.com/api/v1/json/123/"

    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val api: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}
