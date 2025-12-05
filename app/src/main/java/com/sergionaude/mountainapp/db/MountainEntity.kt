package com.sergionaude.mountainapp.db

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class MountainEntity(
    @PrimaryKey
    @ColumnInfo(name = "id") val id: Long? = 1,
    @ColumnInfo(name = "title") val title: String? = "",
    @ColumnInfo(name = "imageurl") val imageurl: String? = "",
    @ColumnInfo(name = "height") val height: String? = ""
    )
