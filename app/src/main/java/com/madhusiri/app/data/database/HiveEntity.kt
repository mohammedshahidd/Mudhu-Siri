package com.madhusiri.app.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "hives")
data class HiveEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val ownerName: String,
    val hiveLabel: String,
    val latitude: Double,
    val longitude: Double,
    val hiveCount: Int = 1,
    val notes: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)
