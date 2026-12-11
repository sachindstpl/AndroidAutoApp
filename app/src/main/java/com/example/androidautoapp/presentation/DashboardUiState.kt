package com.example.androidautoapp.presentation

data class DashboardUiState(
    val speed: Int = 0,
    val gear: String = "P",
    val isParkingBrakeEngaged: Boolean = false,
    val batteryPercentage: Int = 0,
    val fuelPercentage: Int = 0,
    val temperature: Int = 0,
    val isConnected: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)