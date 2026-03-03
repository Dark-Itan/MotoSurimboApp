package com.motosurimbo.domain.repositories

import com.motosurimbo.domain.entities.MotoUnit

interface UnitRepository {
    suspend fun getUnits(): List<MotoUnit>
    suspend fun getUnitById(id: Int): MotoUnit?
    suspend fun createUnit(unitNumber: String, driverName: String, licensePlate: String, status: String, shift: String): MotoUnit
    suspend fun updateUnit(id: Int, unitNumber: String, driverName: String, licensePlate: String, status: String, shift: String): MotoUnit?
    suspend fun deleteUnit(id: Int): Boolean
}