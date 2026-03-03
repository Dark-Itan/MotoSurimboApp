package com.motosurimbo.domain.usecases

import com.motosurimbo.domain.entities.MotoUnit
import com.motosurimbo.domain.repositories.UnitRepository

class UpdateUnitUseCase(
    private val repository: UnitRepository
) {
    suspend operator fun invoke(
        id: Int,
        unitNumber: String,
        driverName: String,
        licensePlate: String,
        status: String,
        shift: String
    ): MotoUnit? {
        return repository.updateUnit(id, unitNumber, driverName, licensePlate, status, shift)
    }
}