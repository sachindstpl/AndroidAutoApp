package com.example.androidautoapp.data.datasource

import android.car.Car
import android.car.hardware.property.CarPropertyManager
import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class AaosCarProvider @Inject constructor(
    @ApplicationContext context: Context
) {
    private val car: Car = Car.createCar(context.applicationContext)

    val carPropertyManager: CarPropertyManager
        get() {
            return car.getCarManager(
                Car.PROPERTY_SERVICE
            ) as? CarPropertyManager
                ?: throw IllegalStateException(
                    "CarPropertyManager unavailable"
                )
        }

    fun disconnect() {
        car.disconnect()
    }
}