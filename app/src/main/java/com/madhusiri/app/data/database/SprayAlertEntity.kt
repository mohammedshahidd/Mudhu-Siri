package com.madhusiri.app.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "spray_alerts")
data class SprayAlertEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val farmerName: String,
    val latitude: Double,
    val longitude: Double,
    val pesticideName: String? = null,
    val radiusKm: Double = 2.0,
    val sprayDate: Long,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)
