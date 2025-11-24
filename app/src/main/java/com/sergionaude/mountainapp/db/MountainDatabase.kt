package com.sergionaude.mountainapp.db

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [MountainEntity::class], version = 1, exportSchema = false)
abstract class MountainDatabase : RoomDatabase(){
    abstract fun mountainDao(): MountainDao

}