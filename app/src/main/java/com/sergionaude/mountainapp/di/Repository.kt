package com.sergionaude.mountainapp.di

import com.sergionaude.mountainapp.db.MountainDao
import com.sergionaude.mountainapp.network.NetworkService
import com.sergionaude.mountainapp.repository.MainRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(ViewModelComponent::class)
object Repository {

    @Provides
    @ViewModelScoped
    fun provideMainRepository(
        networkService: NetworkService,
        dao: MountainDao
    ): MainRepository{
        return MainRepository(networkService = networkService, mountainDao = dao)
    }
}