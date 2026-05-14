package com.madhusiri.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.madhusiri.app.data.database.AppDatabase
import com.madhusiri.app.data.repository.HealthCheckRepository
import com.madhusiri.app.data.repository.HiveRepository
import com.madhusiri.app.data.repository.SprayAlertRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DashboardViewModel(application: Application) : AndroidViewModel(application) {

    private val hiveRepository: HiveRepository
    private val sprayAlertRepository: SprayAlertRepository
    private val healthCheckRepository: HealthCheckRepository

    val totalHiveLocations: Flow<Int>
    val totalColonies: Flow<Int>
    val activeAlertCount: Flow<Int>
    val totalHoneyKg: Flow<Double>
    val healthyHiveCount: Flow<Int>

    init {
        val db = AppDatabase.getDatabase(application)
        hiveRepository = HiveRepository(db.hiveDao())
        sprayAlertRepository = SprayAlertRepository(db.sprayAlertDao())
        healthCheckRepository = HealthCheckRepository(db.healthCheckDao())

        totalHiveLocations = hiveRepository.getTotalHiveCount()
        totalColonies = hiveRepository.getTotalBeeColonies().map { it ?: 0 }
        activeAlertCount = sprayAlertRepository.getActiveAlertCount()
        totalHoneyKg = healthCheckRepository.getTotalHoneyProduction().map { it ?: 0.0 }
        healthyHiveCount = healthCheckRepository.getHealthyHiveCount()
    }
}
