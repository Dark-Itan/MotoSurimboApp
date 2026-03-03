package com.motosurimbo.domain.usecases

import com.motosurimbo.domain.entities.MotoUnit  // ← CAMBIADO
import com.motosurimbo.domain.repositories.UnitRepository

class CreateUnitUseCase(
    private val repository: UnitRepository
) {
    suspend operator fun invoke(
        unitNumber: String,
        driverName: String,
        licensePlate: String,
        status: String,
        shift: String
    ): MotoUnit {  // ← CAMBIADO
        return repository.createUnit(unitNumber, driverName, licensePlate, status, shift)
    }
}