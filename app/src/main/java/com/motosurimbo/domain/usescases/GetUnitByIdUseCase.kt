package com.motosurimbo.domain.usecases

import com.motosurimbo.domain.entities.MotoUnit  // ← CAMBIADO
import com.motosurimbo.domain.repositories.UnitRepository

class GetUnitByIdUseCase(
    private val repository: UnitRepository
) {
    suspend operator fun invoke(id: Int): MotoUnit? {  // ← CAMBIADO
        return repository.getUnitById(id)
    }
}