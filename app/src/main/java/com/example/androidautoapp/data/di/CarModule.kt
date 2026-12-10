package com.example.androidautoapp.data.di

import android.content.Context
import com.example.androidautoapp.data.datasource.AaosCarProvider
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object CarModule {

    @Provides
    @Singleton
    fun provideAaosCarProvider(
        @ApplicationContext context: Context
    ): AaosCarProvider {
        return AaosCarProvider(context)
    }
}