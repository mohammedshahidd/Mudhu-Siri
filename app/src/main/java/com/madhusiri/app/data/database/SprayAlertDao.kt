package com.madhusiri.app.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SprayAlertDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(alert: SprayAlertEntity): Long

    @Update
    suspend fun update(alert: SprayAlertEntity)

    @Delete
    suspend fun delete(alert: SprayAlertEntity)

    @Query("SELECT * FROM spray_alerts WHERE isActive = 1 ORDER BY sprayDate DESC")
    fun getActiveAlerts(): Flow<List<SprayAlertEntity>>

    @Query("SELECT * FROM spray_alerts ORDER BY createdAt DESC")
    fun getAllAlerts(): Flow<List<SprayAlertEntity>>

    @Query("SELECT COUNT(*) FROM spray_alerts WHERE isActive = 1")
    fun getActiveAlertCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM spray_alerts")
    fun getTotalAlertCount(): Flow<Int>

    @Query("UPDATE spray_alerts SET isActive = 0 WHERE id = :id")
    suspend fun deactivateAlert(id: Int)

    @Query("""
        SELECT * FROM spray_alerts WHERE isActive = 1
        AND ABS(latitude - :lat) < :degreeRange 
        AND ABS(longitude - :lon) < :degreeRange
        ORDER BY sprayDate DESC
    """)
    fun getAlertsNearLocation(lat: Double, lon: Double, degreeRange: Double = 0.018): Flow<List<SprayAlertEntity>>
}
