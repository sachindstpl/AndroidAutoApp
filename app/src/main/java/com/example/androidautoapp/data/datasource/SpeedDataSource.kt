package com.example.androidautoapp.data.datasource

import kotlinx.coroutines.flow.Flow

interface SpeedDataSource {
    fun observeSpeedKmh(): Flow<Int>
}