package com.madhusiri.app.data.database

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "health_checks",
    foreignKeys = [
        ForeignKey(
            entity = HiveEntity::class,
            parentColumns = ["id"],
            childColumns = ["hiveId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["hiveId"])]
)
data class HealthCheckEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val hiveId: Int,
    val healthStatus: String, // "Healthy", "Weak", "Critical", "Dead"
    val honeyProductionKg: Double = 0.0,
    val queenPresent: Boolean = true,
    val broodPattern: String? = null, // "Good", "Spotty", "None"
    val pestIssues: String? = null,
    val notes: String? = null,
    val checkDate: Long = System.currentTimeMillis()
)
