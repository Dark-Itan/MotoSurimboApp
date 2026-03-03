package com.motosurimbo.data.datasources.remote.mapper

import com.motosurimbo.data.datasources.remote.models.UnitDto
import com.motosurimbo.domain.entities.MotoUnit


fun UnitDto.toDomain(): MotoUnit = MotoUnit(
    id = id,
    unitNumber = unitNumber,
    driverName = driverName,
    licensePlate = licensePlate,
    status = status,
    shift = shift
)


fun MotoUnit.toDto(): UnitDto = UnitDto(
    id = id,
    unitNumber = unitNumber,
    driverName = driverName,
    licensePlate = licensePlate,
    status = status,
    shift = shift
)