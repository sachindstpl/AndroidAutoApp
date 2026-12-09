package com.example.androidautoapp.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.androidautoapp.VehicleUiState

@Composable
fun SmartCarDashboard(){
    val vehicleState = VehicleUiState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF101820))
            .padding(24.dp)
    ) {
        DashboardHeader()

        Spacer(modifier = Modifier.height(32.dp))

        SpeedometerSection(
            speed = vehicleState.speed,
            gear = vehicleState.gear
        )

        Spacer(modifier = Modifier.height(32.dp))

        VehicleStatusSection(
            battery = vehicleState.batteryPercentage,
            fuel = vehicleState.fuelPercentage,
            temperature = vehicleState.temperature
        )

    }
}