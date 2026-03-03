    package com.motosurimbo.data.datasources.remote.models

    import kotlinx.serialization.Serializable

    @Serializable
    data class CreateUnitRequest(
        val unitNumber: String,
        val driverName: String,
        val licensePlate: String,
        val status: String,
        val shift: String
    )