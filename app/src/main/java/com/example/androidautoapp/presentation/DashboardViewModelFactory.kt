package com.example.androidautoapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.androidautoapp.domain.VehicleRepository


class DashboardViewModelFactory(
    private val repository: VehicleRepository
): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(
                DashboardViewModel::class.java
        )) {
            @Suppress("UNCHECKED_CAST")
            return DashboardViewModel(repository) as T
        }

            throw IllegalArgumentException(
                "Unknown ViewModel class"
            )

    }
}