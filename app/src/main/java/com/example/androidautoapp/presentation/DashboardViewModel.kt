package com.example.androidautoapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidautoapp.data.datasource.AaosCarConnection
import com.example.androidautoapp.data.datasource.SpeedDataSource
import com.example.androidautoapp.domain.VehicleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: VehicleRepository,
    private val speedDataSource: SpeedDataSource,
    private val carConnection: AaosCarConnection

): ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState = _uiState.asStateFlow()

    val isCarConnected: StateFlow<Boolean> =
        carConnection.carPropertyManager
            .map { it != null }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = false
            )

    init {
     //   observeVehicleData()
        observeRealVehicleSpeed()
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
                        speed = getSpeedKmh(vehicleData.speed),
                        gear = getGearLabel(vehicleData.gear),
                        isParkingBrakeEngaged = vehicleData.isParkingBrakeEngaged,
                        batteryPercentage = vehicleData.batteryPercentage,
                        fuelPercentage = vehicleData.fuelPercentage,
                        temperature = vehicleData.temperature,
                        isConnected = true,
                        isLoading = false
                    )
                }
        }
    }

    private fun observeRealVehicleSpeed() {
        viewModelScope.launch {
            speedDataSource.observeVehicleDataRec()
                .catch { error ->
                    _uiState.update {
                        it.copy(
                            errorMessage = error.message
                        )
                    }
                }
                .collect { vehicleData ->

                    _uiState.update {
                        it.copy(
                            speed = getSpeedKmh(vehicleData.speed),
                            gear = getGearLabel(vehicleData.gear),
                            isParkingBrakeEngaged = vehicleData.isParkingBrakeEngaged,
                            isConnected = isCarConnected.value,
                            isLoading = false
                        )
                    }
                }
        }
    }

    private fun getSpeedKmh(speed: Float): Int {
        return (speed * 3.6f).toInt()
    }

    private fun getGearLabel(gear: Int): String {
        return when (gear) {
            0 -> "N"
            1 -> "R"
            2 -> "N"
            4 -> "D"
            else -> "Unknown"
        }
    }
}