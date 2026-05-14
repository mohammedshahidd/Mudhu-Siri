package com.madhusiri.app.data.repository

import com.madhusiri.app.data.database.HealthCheckDao
import com.madhusiri.app.data.database.HealthCheckEntity
import kotlinx.coroutines.flow.Flow

class HealthCheckRepository(private val dao: HealthCheckDao) {

    fun getHealthChecksForHive(hiveId: Int): Flow<List<HealthCheckEntity>> =
        dao.getHealthChecksForHive(hiveId)

    fun getLatestHealthCheck(hiveId: Int): Flow<HealthCheckEntity?> =
        dao.getLatestHealthCheck(hiveId)

    suspend fun insert(check: HealthCheckEntity): Long = dao.insert(check)

    fun getTotalHoneyProduction(): Flow<Double?> = dao.getTotalHoneyProduction()

    fun getHealthyHiveCount(): Flow<Int> = dao.getHealthyHiveCount()
}
