package com.example.androidautoapp.data.model

data class VehicleData(
    val speed: Float = 0F,
    val gear: Int = 0,
    val isParkingBrakeEngaged: Boolean = false,
    val batteryPercentage: Int = 0,
    val fuelPercentage: Int = 0,
    val temperature: Int = 0
)