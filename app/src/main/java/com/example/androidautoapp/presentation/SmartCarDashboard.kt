package com.example.androidautoapp.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun SmartCarDashboard(
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val isCarConnected by viewModel.isCarConnected.collectAsStateWithLifecycle()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF101820))
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DashboardHeader()

        Spacer(modifier = Modifier.height(32.dp))

        if(!isCarConnected) {
                Text(
                    text = "Car Service Not Connected",
                    color = Color.Red
                )
        } else {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    color = Color.White
                )
            } else if (uiState.errorMessage != null) {
                Text(
                    text = uiState.errorMessage ?: "Unknown error",
                    color = Color.Red
                )
            } else {
                SpeedometerSection(
                    speed = uiState.speed,
                    gear = uiState.gear,
                    isParkingBrakeEngaged = uiState.isParkingBrakeEngaged
                )

                Spacer(modifier = Modifier.height(32.dp))

                VehicleStatusSection(
                    battery = uiState.batteryPercentage,
                    fuel = uiState.fuelPercentage,
                    temperature = uiState.temperature
                )
            }
        }

    }
}