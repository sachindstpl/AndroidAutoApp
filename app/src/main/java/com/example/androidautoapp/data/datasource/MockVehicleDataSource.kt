package com.example.androidautoapp.data.datasource

import com.example.androidautoapp.data.model.VehicleData
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.time.Duration.Companion.milliseconds

class MockVehicleDataSource: VehicleDataSource {
    override fun observerVehicleData(): Flow<VehicleData> = flow {

        val vehicleUpdates = listOf(

            VehicleData(
                speed = 0,
                gear = "P",
                batteryPercentage = 85,
                fuelPercentage = 70,
                temperature = 28
            ),

            VehicleData(
                speed = 20,
                gear = "D",
                batteryPercentage = 85,
                fuelPercentage = 70,
                temperature = 28
            ),

            VehicleData(
                speed = 40,
                gear = "D",
                batteryPercentage = 85,
                fuelPercentage = 70,
                temperature = 28
            ),

            VehicleData(
                speed = 60,
                gear = "D",
                batteryPercentage = 84,
                fuelPercentage = 70,
                temperature = 28
            ),

            VehicleData(
                speed = 80,
                gear = "D",
                batteryPercentage = 84,
                fuelPercentage = 69,
                temperature = 28
            ),

            VehicleData(
                speed = 0,
                gear = "P",
                batteryPercentage = 84,
                fuelPercentage = 69,
                temperature = 28
            )
        )

        while (true) {

            vehicleUpdates.forEach { vehicleData ->

                emit(vehicleData)

                delay(2000.milliseconds)
            }
        }
    }
}