package com.example.androidautoapp.data.di

import com.example.androidautoapp.data.datasource.AaosVehicleDataSource
import com.example.androidautoapp.data.datasource.MockVehicleDataSource
import com.example.androidautoapp.data.datasource.SpeedDataSource
import com.example.androidautoapp.data.datasource.VehicleDataSource
import com.example.androidautoapp.data.repository.VehicleRepositoryImpl
import com.example.androidautoapp.domain.VehicleRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModuleUsingBind {

    @Binds
    @Singleton
    abstract fun bindRepositoryInterfaceToImpl(
        impl: VehicleRepositoryImpl
    ): VehicleRepository

    @Binds
    @Singleton
    abstract fun bindVehicleDataSourceInterfaceToImpl(
        impl: MockVehicleDataSource
    ): VehicleDataSource

    @Binds
    @Singleton
    abstract fun bindSpeedDataSourceInterfaceToImpl(
        impl: AaosVehicleDataSource
    ): SpeedDataSource
}