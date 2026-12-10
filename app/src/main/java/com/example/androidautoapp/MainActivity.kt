package com.example.androidautoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.androidautoapp.data.datasource.MockVehicleDataSource
import com.example.androidautoapp.data.repository.VehicleRepositoryImpl
import com.example.androidautoapp.presentation.DashboardViewModel
import com.example.androidautoapp.presentation.DashboardViewModelFactory
import com.example.androidautoapp.presentation.SmartCarDashboard
import com.example.androidautoapp.ui.theme.AndroidAutoAppTheme


class MainActivity : ComponentActivity() {

    private val viewModel: DashboardViewModel by viewModels() {
        val dataSource = MockVehicleDataSource()
        val repository = VehicleRepositoryImpl(dataSource)
        DashboardViewModelFactory(repository)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidAutoAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SmartCarDashboard(viewModel)
                }
            }
        }
    }
}