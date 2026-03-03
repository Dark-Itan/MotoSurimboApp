package com.motosurimbo.data.repositories

import com.motosurimbo.data.datasources.remote.mapper.toDomain
import com.motosurimbo.data.datasources.remote.models.CreateUnitRequest
import com.motosurimbo.data.di.MotoSurimboProvider
import com.motosurimbo.domain.entities.MotoUnit // 1. CAMBIO AQUÍ
import com.motosurimbo.domain.repositories.UnitRepository

class UnitRepositoryImpl : UnitRepository {

    private val api = MotoSurimboProvider.api

    // 2. CAMBIO: List<MotoUnit>
    override suspend fun getUnits(): List<MotoUnit> {
        return try {
            api.getUnits().map { it.toDomain() }
        } catch (e: Exception) {
            emptyList()
        }
    }

    // 3. CAMBIO: MotoUnit?
    override suspend fun getUnitById(id: Int): MotoUnit? {
        return try {
            api.getUnitById(id).toDomain()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun createUnit(
        unitNumber: String,
        driverName: String,
        licensePlate: String,
        status: String,
        shift: String
    ): MotoUnit { // 4. CAMBIO: MotoUnit
        val request = CreateUnitRequest(unitNumber, driverName, licensePlate, status, shift)
        return api.createUnit(request).toDomain()
    }

    override suspend fun updateUnit(
        id: Int,
        unitNumber: String,
        driverName: String,
        licensePlate: String,
        status: String,
        shift: String
    ): MotoUnit? { // 5. CAMBIO: MotoUnit?
        return try {
            val request = CreateUnitRequest(unitNumber, driverName, licensePlate, status, shift)
            api.updateUnit(id, request).toDomain()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun deleteUnit(id: Int): Boolean {
        return try {
            val response = api.deleteUnit(id)
            response.isSuccessful
        } catch (e: Exception) {
            false
        }
    }
}