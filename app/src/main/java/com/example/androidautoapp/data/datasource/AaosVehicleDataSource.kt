package com.example.androidautoapp.data.datasource

import android.car.VehiclePropertyIds
import android.car.hardware.CarPropertyValue
import android.car.hardware.property.CarPropertyManager
import android.util.Log
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AaosVehicleDataSource @Inject constructor(
    private val carProvider: AaosCarProvider
): SpeedDataSource {
    private val carPropertyManager = carProvider.carPropertyManager

    fun observeSpeed(): Flow<Float> = callbackFlow {
        val callback = object : CarPropertyManager.CarPropertyEventCallback {
            override fun onChangeEvent(value: CarPropertyValue<*>?) {
                if (value?.propertyId == VehiclePropertyIds.PERF_VEHICLE_SPEED) {
                    if (
                        value.propertyId ==
                        VehiclePropertyIds.PERF_VEHICLE_SPEED &&
                        value.status == CarPropertyValue.STATUS_AVAILABLE
                    ) {

                        val speedMps =
                            value.value as Float

                        trySend(speedMps)
                    }
                }
            }

            override fun onErrorEvent(value: Int, p1: Int) {
                Log.e(
                    "AAOS",
                    "Vehicle property error: $value"
                )
            }


        }

        // Older AAOS-compatible API
        val registered =
            carPropertyManager.registerCallback(
                callback,
                VehiclePropertyIds.PERF_VEHICLE_SPEED,
                CarPropertyManager.SENSOR_RATE_UI
            )

        if (!registered) {
            close(
                IllegalStateException(
                    "Unable to register vehicle speed callback"
                )
            )
        }

        awaitClose {
            carPropertyManager.unregisterCallback(
                callback,
                VehiclePropertyIds.PERF_VEHICLE_SPEED
            )
        }
    }

    override fun observeSpeedKmh(): Flow<Int> {
        return observeSpeed().map { speedMps ->
            (speedMps * 3.6f).toInt()
        }
    }

}