package com.motosurimbo.data.di

import retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.motosurimbo.data.datasources.remote.api.MotoSurimboApi
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

object MotoSurimboProvider {

    private const val BASE_URL = "http://34.231.101.185:8080/"


    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    private val contentType = "application/json".toMediaType()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(json.asConverterFactory(contentType))
        .build()

    val api: MotoSurimboApi = retrofit.create(MotoSurimboApi::class.java)
}