package com.example.androidautoapp.domain

import com.example.androidautoapp.data.VehicleData
import kotlinx.coroutines.flow.Flow

interface VehicleDataSource {
    fun observerVehicleData(): Flow<VehicleData>
}