package com.sergionaude.mountainapp.db

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface MountainDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMountainList(images: List<MountainEntity>)

    @Query("SELECT * FROM MountainEntity WHERE id=:id")
    suspend fun getMountain(id: Int) : MountainEntity

    @Query("SELECT * FROM MountainEntity")
    suspend fun getMountainList() : List<MountainEntity>
}