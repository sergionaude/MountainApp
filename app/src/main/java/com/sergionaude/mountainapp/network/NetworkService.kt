package com.sergionaude.mountainapp.network

import com.sergionaude.mountainapp.db.MountainEntity
import com.skydoves.sandwich.ApiResponse
import retrofit2.http.GET

interface NetworkService {
    @GET(value = "image.json")
    suspend fun retrieveMountainList(): ApiResponse<List<MountainEntity>>
}