package com.motosurimbo.data.datasources.remote.api

import com.motosurimbo.data.datasources.remote.models.LoginRequest
import com.motosurimbo.data.datasources.remote.models.LoginResponse
import com.motosurimbo.data.datasources.remote.models.UnitDto
import com.motosurimbo.data.datasources.remote.models.CreateUnitRequest
import retrofit2.http.*

interface MotoSurimboApi {

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @GET("units")
    suspend fun getUnits(): List<UnitDto>

    @GET("units/{id}")
    suspend fun getUnitById(@Path("id") id: Int): UnitDto

    @POST("units")
    suspend fun createUnit(@Body request: CreateUnitRequest): UnitDto

    @PUT("units/{id}")
    suspend fun updateUnit(@Path("id") id: Int, @Body request: CreateUnitRequest): UnitDto

    @DELETE("units/{id}")
    suspend fun deleteUnit(@Path("id") id: Int): retrofit2.Response<Unit>
}