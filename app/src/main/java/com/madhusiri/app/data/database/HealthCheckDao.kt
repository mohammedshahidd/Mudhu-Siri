package com.madhusiri.app.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface HealthCheckDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(check: HealthCheckEntity): Long

    @Query("SELECT * FROM health_checks WHERE hiveId = :hiveId ORDER BY checkDate DESC")
    fun getHealthChecksForHive(hiveId: Int): Flow<List<HealthCheckEntity>>

    @Query("SELECT * FROM health_checks WHERE hiveId = :hiveId ORDER BY checkDate DESC LIMIT 1")
    fun getLatestHealthCheck(hiveId: Int): Flow<HealthCheckEntity?>

    @Query("SELECT SUM(honeyProductionKg) FROM health_checks")
    fun getTotalHoneyProduction(): Flow<Double?>

    @Query("SELECT COUNT(DISTINCT hiveId) FROM health_checks WHERE healthStatus = 'Healthy'")
    fun getHealthyHiveCount(): Flow<Int>

    @Query("DELETE FROM health_checks WHERE hiveId = :hiveId")
    suspend fun deleteAllForHive(hiveId: Int)
}
