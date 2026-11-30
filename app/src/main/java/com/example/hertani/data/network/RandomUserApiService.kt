package com.example.hertani.data.network

import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

data class RandomUserResponse(val results: List<UserResult>?)
data class UserResult(val name: UserName?)
data class UserName(val first: String?, val last: String?)

interface RandomUserApiService {
    @GET("api/")
    suspend fun obtenerUsuarioAleatorio(): Response<RandomUserResponse>
}

object RandomUserClient {
    val api: RandomUserApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://randomuser.me/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(RandomUserApiService::class.java)
    }
}
