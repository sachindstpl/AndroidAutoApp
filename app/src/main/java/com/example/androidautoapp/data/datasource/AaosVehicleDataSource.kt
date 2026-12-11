package com.example.androidautoapp.data.datasource

import android.car.VehiclePropertyIds
import android.car.hardware.CarPropertyValue
import android.car.hardware.property.CarPropertyManager
import android.util.Log
import com.example.androidautoapp.data.model.VehicleData
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AaosVehicleDataSource @Inject constructor(
    private val carProvider: AaosCarProvider
): SpeedDataSource {
    private val carPropertyManager = carProvider.carPropertyManager

    fun observeVehicleData(): Flow<VehicleData> = callbackFlow {
        var speed = 0f
        var gear = 0
        var parkingBrake = false

        fun emitUpdatedData() {
            trySend(
                VehicleData(
                    speed = speed,
                    gear = gear,
                    isParkingBrakeEngaged = parkingBrake
                )
            )
        }
        val callback = object : CarPropertyManager.CarPropertyEventCallback {
            override fun onChangeEvent(value: CarPropertyValue<*>?) {
                if(value?.status != CarPropertyValue.STATUS_AVAILABLE) return
                when(value.propertyId) {
                    VehiclePropertyIds.PERF_VEHICLE_SPEED -> {
                        speed = value.value as Float
                    }
                    VehiclePropertyIds.CURRENT_GEAR -> {
                        gear = value.value as Int
                    }
                    VehiclePropertyIds.PARKING_BRAKE_ON -> {
                        parkingBrake = value.value as Boolean
                    }
                }
                emitUpdatedData()
            }

            override fun onErrorEvent(value: Int, p1: Int) {
                Log.e(
                    "AAOS",
                    "Vehicle property error: $value"
                )
            }


        }
        val propertyIds = listOf(
            VehiclePropertyIds.PERF_VEHICLE_SPEED,
            VehiclePropertyIds.CURRENT_GEAR,
            VehiclePropertyIds.PARKING_BRAKE_ON
        )
        val registeredProperties = mutableListOf<Int>()

        propertyIds.forEach { propertyId ->
            val config = carPropertyManager.getCarPropertyConfig(propertyId)

            if (config == null) {
                Log.w("AAOS", "Property not supported: $propertyId")
                return@forEach
            }

            try {
                val registered = carPropertyManager.registerCallback(
                    callback,
                    propertyId,
                    CarPropertyManager.SENSOR_RATE_UI
                )

                if (registered) {
                    registeredProperties.add(propertyId)
                } else {
                    Log.w("AAOS", "Registration failed: $propertyId")
                }
            } catch (exception: SecurityException) {
                Log.e(
                    "AAOS",
                    "Permission missing for property: $propertyId",
                    exception
                )
            }
        }

        awaitClose {
            registeredProperties.forEach { propertyId ->
                carPropertyManager.unregisterCallback(
                    callback,
                    propertyId
                )
            }
        }
    }

    override fun observeVehicleDataRec(): Flow<VehicleData> {
        return observeVehicleData().map { vehicleData ->
            VehicleData(
                speed = vehicleData.speed,
                gear = vehicleData.gear,
                isParkingBrakeEngaged = vehicleData.isParkingBrakeEngaged
            )
        }
    }

}