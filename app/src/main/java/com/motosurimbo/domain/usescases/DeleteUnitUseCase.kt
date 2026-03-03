package com.motosurimbo.domain.usecases

import com.motosurimbo.domain.repositories.UnitRepository

class DeleteUnitUseCase(
    private val repository: UnitRepository
) {
    suspend operator fun invoke(id: Int): Boolean {
        return repository.deleteUnit(id)
    }
}