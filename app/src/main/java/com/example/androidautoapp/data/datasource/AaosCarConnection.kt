package com.example.androidautoapp.data.datasource

import android.car.Car
import android.car.hardware.property.CarPropertyManager
import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AaosCarConnection(
    context: Context
) {
    private val _carPropertyManager =
        MutableStateFlow<CarPropertyManager?>(null)

    val carPropertyManager: StateFlow<CarPropertyManager?> =
        _carPropertyManager.asStateFlow()

    private val lifecycleListener = Car.CarServiceLifecycleListener { car, ready ->
        if (ready) {
            val manager =
                car.getCarManager(
                    Car.PROPERTY_SERVICE
                ) as? CarPropertyManager

            _carPropertyManager.value = manager

            Log.d(
                "AAOS",
                "Car Service Connected"
            )
        } else {

            _carPropertyManager.value = null

            Log.e(
                "AAOS",
                "Car Service Disconnected"
            )
        }
    }

    private val car: Car? = Car.createCar(
        context.applicationContext,
        Handler(Looper.getMainLooper()),
        Car.CAR_WAIT_TIMEOUT_DO_NOT_WAIT,
        lifecycleListener
    )

    fun disconnect() {
        _carPropertyManager.value = null
        car?.disconnect()
    }
}