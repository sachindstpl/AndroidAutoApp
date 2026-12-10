package com.example.androidautoapp.domain

import com.example.androidautoapp.data.model.VehicleData
import kotlinx.coroutines.flow.Flow

interface VehicleRepository {
    fun observerVehicleData(): Flow<VehicleData>
}