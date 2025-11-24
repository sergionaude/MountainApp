package com.sergionaude.mountainapp.di

import android.app.Application
import androidx.room.Room
import com.sergionaude.mountainapp.BuildConfig
import com.sergionaude.mountainapp.db.MountainDao
import com.sergionaude.mountainapp.db.MountainDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object LocalStorage {

    @Singleton
    @Provides
    fun providesMountainDao(appDatabase: MountainDatabase) : MountainDao{
        return appDatabase.mountainDao()
    }

    @Singleton
    @Provides
    fun providesImageDatabase(application: Application): MountainDatabase{
        return Room.databaseBuilder(
            context = application,
            klass = MountainDatabase::class.java,
            name = BuildConfig.DATABASE_NAME,
        ).fallbackToDestructiveMigration()
            .build()
    }
}