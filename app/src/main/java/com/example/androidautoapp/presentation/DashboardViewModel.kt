package com.example.androidautoapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidautoapp.domain.VehicleRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

class DashboardViewModel(
    private val repository: VehicleRepository
): ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState = _uiState.asStateFlow()

    init {
        observeVehicleData()
    }
    private fun observeVehicleData(){
        viewModelScope.launch {
            repository.observerVehicleData()
                .onStart {
                   _uiState.value =  _uiState.value.copy(
                            isLoading = true
                        )
                }
                .catch { exception ->
                    _uiState.value = _uiState.value.copy(
                        errorMessage = exception.message,
                        isLoading = false
                    )
                }
                .collect { vehicleData ->
                    _uiState.value = _uiState.value.copy(
                        speed = vehicleData.speed,
                        gear = vehicleData.gear,
                        batteryPercentage = vehicleData.batteryPercentage,
                        fuelPercentage = vehicleData.fuelPercentage,
                        temperature = vehicleData.temperature,
                        isConnected = true,
                        isLoading = false
                    )
                }
        }
    }
}