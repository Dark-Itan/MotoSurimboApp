package com.motosurimbo.domain.entities

data class MotoUnit(
    val id: Int,
    val unitNumber: String,
    val driverName: String,
    val licensePlate: String,
    val status: String,
    val shift: String
)