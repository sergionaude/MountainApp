package com.sergionaude.mountainapp.di

import android.content.Context
import coil.ImageLoader
import com.sergionaude.mountainapp.BuildConfig
import com.sergionaude.mountainapp.network.NetworkService
import com.sergionaude.mountainapp.network.RequestInterceptor
import com.skydoves.sandwich.retrofit.adapters.ApiResponseCallAdapterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object Network {

    @Provides
    @Singleton
    fun okHttpClient(@ApplicationContext context: Context): OkHttpClient{
        return OkHttpClient.Builder()
            .addNetworkInterceptor(RequestInterceptor())
            .build()
    }

    @Provides
    @Singleton
    fun ImageLoader(@ApplicationContext context: Context, okHttpClient: OkHttpClient): ImageLoader{
        return ImageLoader.Builder(context = context)
            .okHttpClient{okHttpClient}.build()
    }

    @Provides
    @Singleton
    fun Retrofit(okHttpClient: OkHttpClient): Retrofit{
        return Retrofit.Builder()
            .client(okHttpClient)
            .baseUrl(BuildConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .addCallAdapterFactory(ApiResponseCallAdapterFactory.create()) // Sandwich
            .build()
    }

    @Provides
    @Singleton
    fun provideNetworkService(retrofit: Retrofit): NetworkService{
        return retrofit.create(NetworkService::class.java)
    }
}