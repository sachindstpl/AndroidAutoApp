package com.example.androidautoapp.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SpeedometerSection(
    speed: Int,
    gear: String,
    isParkingBrakeEngaged: Boolean = false
){
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "$speed",
            color = Color.White,
            fontSize = 90.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "km/h",
            color = Color.LightGray,
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "GEAR: $gear",
            color = Color.Green,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = if (isParkingBrakeEngaged) "Parking Brake: ON" else "Parking Brake: OFF",
            color = if (isParkingBrakeEngaged) Color.Red else Color.Gray,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
    }

}