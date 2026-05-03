package com.example.aimlproject.Backend

import com.example.aimlproject.DataconvertfromJSON.Response
import com.example.aimlproject.DataconvertfromJSON.SendData
import retrofit2.http.Body
import retrofit2.http.POST

interface RRetrofit {

    @POST("predict")
    suspend fun predictenergy(
        @Body send : SendData
    ): Response


}