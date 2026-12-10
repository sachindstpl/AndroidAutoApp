package com.example.androidautoapp.data.datasource

import com.example.androidautoapp.data.model.VehicleData
import kotlinx.coroutines.flow.Flow

interface VehicleDataSource {
    fun observerVehicleData(): Flow<VehicleData>
}