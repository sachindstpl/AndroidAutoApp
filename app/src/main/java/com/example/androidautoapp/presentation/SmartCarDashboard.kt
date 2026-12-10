package com.example.androidautoapp.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.androidautoapp.data.datasource.MockVehicleDataSource
import com.example.androidautoapp.data.model.VehicleData
import com.example.androidautoapp.data.repository.VehicleRepositoryImpl

@Composable
fun SmartCarDashboard() {
    val dataSource = MockVehicleDataSource()
    val repository = VehicleRepositoryImpl(dataSource)

    val vehicleState = remember {
        mutableStateOf(VehicleData())
    }

    LaunchedEffect(Unit) {
        repository.observerVehicleData().collect { vehicleData ->
                vehicleState.value = vehicleData
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF101820))
            .padding(24.dp)
    ) {
        DashboardHeader()

        Spacer(modifier = Modifier.height(32.dp))

        SpeedometerSection(
            speed = vehicleState.value.speed,
            gear = vehicleState.value.gear
        )

        Spacer(modifier = Modifier.height(32.dp))

        VehicleStatusSection(
            battery = vehicleState.value.batteryPercentage,
            fuel = vehicleState.value.fuelPercentage,
            temperature = vehicleState.value.temperature
        )

    }
}