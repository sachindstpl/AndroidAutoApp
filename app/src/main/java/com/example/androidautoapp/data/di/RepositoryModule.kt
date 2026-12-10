package com.example.androidautoapp.data.di

import com.example.androidautoapp.data.datasource.MockVehicleDataSource
import com.example.androidautoapp.data.datasource.VehicleDataSource
import com.example.androidautoapp.data.repository.VehicleRepositoryImpl
import com.example.androidautoapp.domain.VehicleRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
//Tried using Provide to provide dependencies
/*
@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideRepository(
        dataSource: VehicleDataSource
    ): VehicleRepository {
        return VehicleRepositoryImpl(
            dataSource
        )
    }

    @Provides
    @Singleton
    fun provideDataSource(): VehicleDataSource {
        return MockVehicleDataSource()
    }
}*/
