package com.motosurimbo.domain.usecases

import com.motosurimbo.domain.entities.MotoUnit  // ← CAMBIADO
import com.motosurimbo.domain.repositories.UnitRepository

class GetUnitsUseCase(
    private val repository: UnitRepository
) {
    suspend operator fun invoke(): List<MotoUnit> {  // ← CAMBIADO
        return repository.getUnits()
    }
}