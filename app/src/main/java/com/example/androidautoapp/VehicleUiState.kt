package com.example.androidautoapp

data class VehicleUiState(
    val speed: Int = 60,
    val gear: String = "D",
    val batteryPercentage: Int = 85,
    val fuelPercentage: Int = 70,
    val temperature: Int = 28,
    val isDriving: Boolean = true
)
