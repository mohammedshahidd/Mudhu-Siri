package com.madhusiri.app.data.repository

import com.madhusiri.app.data.database.SprayAlertDao
import com.madhusiri.app.data.database.SprayAlertEntity
import kotlinx.coroutines.flow.Flow

class SprayAlertRepository(private val dao: SprayAlertDao) {

    fun getActiveAlerts(): Flow<List<SprayAlertEntity>> = dao.getActiveAlerts()

    fun getAllAlerts(): Flow<List<SprayAlertEntity>> = dao.getAllAlerts()

    fun getActiveAlertCount(): Flow<Int> = dao.getActiveAlertCount()

    fun getTotalAlertCount(): Flow<Int> = dao.getTotalAlertCount()

    suspend fun insert(alert: SprayAlertEntity): Long = dao.insert(alert)

    suspend fun update(alert: SprayAlertEntity) = dao.update(alert)

    suspend fun delete(alert: SprayAlertEntity) = dao.delete(alert)

    suspend fun deactivateAlert(id: Int) = dao.deactivateAlert(id)

    fun getAlertsNearLocation(lat: Double, lon: Double, degreeRange: Double = 0.018): Flow<List<SprayAlertEntity>> =
        dao.getAlertsNearLocation(lat, lon, degreeRange)
}
