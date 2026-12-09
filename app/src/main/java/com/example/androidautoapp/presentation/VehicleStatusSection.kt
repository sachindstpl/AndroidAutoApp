package com.example.androidautoapp.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun VehicleStatusSection(
    battery: Int,
    fuel: Int,
    temperature: Int
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        VehicleInfoCard(
            title = "Battery",
            value = "$battery%",
            modifier = Modifier.weight(1f)
        )

        VehicleInfoCard(
            title = "Fuel",
            value = "$fuel%",
            modifier = Modifier.weight(1f)
        )

        VehicleInfoCard(
            title = "Temperature",
            value = "$temperature°C",
            modifier = Modifier.weight(1f)
        )
    }
}