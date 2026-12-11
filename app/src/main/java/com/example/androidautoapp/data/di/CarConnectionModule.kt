package com.example.androidautoapp.data.di

import android.content.Context
import com.example.androidautoapp.data.datasource.AaosCarConnection
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object CarConnectionModule {

    @Provides
    @Singleton
    fun provideAaosCarConnection(
        @ApplicationContext context: Context
    ): AaosCarConnection {
        return AaosCarConnection(context)
    }
}