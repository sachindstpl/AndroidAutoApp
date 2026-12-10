package com.example.androidautoapp

import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.example.androidautoapp.presentation.SmartCarDashboard
import com.example.androidautoapp.ui.theme.AndroidAutoAppTheme
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val speedPermissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted ->

            if (isGranted) {
                Log.d("AAOS", "CAR_SPEED permission granted")

                // Now start observing vehicle speed
                startDashboard()

            } else {
                Log.e("AAOS", "CAR_SPEED permission denied")
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        checkSpeedPermission()

    }


    private fun checkSpeedPermission() {
        if (
            ContextCompat.checkSelfPermission(
                this,
                "android.car.permission.CAR_SPEED"
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            startDashboard()
        } else {
            speedPermissionLauncher.launch(
                "android.car.permission.CAR_SPEED"
            )
        }
    }

    private fun startDashboard() {
        setContent {
            AndroidAutoAppTheme {
                SmartCarDashboard()
            }
        }
    }
}