package com.example.androidautoapp.data.repository

import com.example.androidautoapp.data.model.VehicleData
import com.example.androidautoapp.data.datasource.VehicleDataSource
import com.example.androidautoapp.domain.VehicleRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class VehicleRepositoryImpl @Inject constructor(
    val vehicleDataSource: VehicleDataSource
): VehicleRepository {
    override fun observerVehicleData(): Flow<VehicleData> {
       return vehicleDataSource.observerVehicleData()
    }
}