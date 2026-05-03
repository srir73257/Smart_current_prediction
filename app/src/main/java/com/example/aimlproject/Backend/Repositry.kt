package com.example.aimlproject.Backend

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import java.util.concurrent.TimeUnit.SECONDS


object Repositry {

    private val client = OkHttpClient.Builder()
        .connectTimeout(30, SECONDS) 
        .readTimeout(30, SECONDS)
        .writeTimeout(30, SECONDS)
        .build()
    val BASE_URL = "https://aiml-project-9d95.onrender.com/"
    val api: RRetrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
            .create(RRetrofit::class.java)
    }
}