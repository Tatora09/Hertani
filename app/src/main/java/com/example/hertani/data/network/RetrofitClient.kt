package com.example.hertani.data.network

import com.example.hertani.model.EstadoCandidatura
import com.google.gson.GsonBuilder
import com.google.gson.JsonPrimitive
import com.google.gson.JsonSerializer
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // Usamos localhost (127.0.0.1) redirigido mediante `adb reverse tcp:8080 tcp:8080`
    // Esto funciona independientemente de la red Wi-Fi en la que te encuentres.
    private const val BASE_URL = "http://127.0.0.1:8080/"

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    private val gson = GsonBuilder()
        .registerTypeAdapter(EstadoCandidatura::class.java, JsonSerializer<EstadoCandidatura> { src, _, _ ->
            JsonPrimitive(src.name)
        })
        .create()

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(ApiService::class.java)
    }
}
