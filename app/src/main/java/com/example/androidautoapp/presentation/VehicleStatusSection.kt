package com.example.androidautoapp.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
        modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        VehicleInfoCard(
            title = "Battery",
            value = "$battery%",
            modifier = Modifier.weight(1f).fillMaxHeight()
        )

        VehicleInfoCard(
            title = "Fuel",
            value = "$fuel%",
            modifier = Modifier.weight(1f).fillMaxHeight()
        )

        VehicleInfoCard(
            title = "Temp.",
            value = "$temperature°C",
            modifier = Modifier.weight(1f).fillMaxHeight()
        )
    }
}