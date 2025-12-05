package com.sergionaude.mountainapp.repository

import android.util.Log
import androidx.annotation.WorkerThread
import com.sergionaude.mountainapp.db.MountainDao
import com.sergionaude.mountainapp.db.MountainEntity
import com.sergionaude.mountainapp.network.NetworkService
import com.skydoves.sandwich.message
import com.skydoves.sandwich.onError
import com.skydoves.sandwich.onException
import com.skydoves.sandwich.suspendOnSuccess
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MainRepository @Inject constructor(
    private val networkService: NetworkService,
    private val mountainDao: MountainDao
) {
    init {
        Log.d("Image repository", "Injecting main repository")
    }

    @WorkerThread
    fun loadMountains(
        onStart:()-> Unit,
        onSuccess:()-> Unit,
        onError:(String)-> Unit
    ) = flow {
        val images: List<MountainEntity> = mountainDao.getMountainList()

        if (images.isEmpty()){
            networkService.retrieveMountainList()
                .suspendOnSuccess {
                    mountainDao.insertMountainList(data)
                    emit(data)
                }
                .onError { onError(message()) }
                .onException { onError(message()) }
        }
        else{
            emit(images)
        }
    }.onStart { onStart() }.onCompletion { onSuccess() }.flowOn(Dispatchers.IO)
}