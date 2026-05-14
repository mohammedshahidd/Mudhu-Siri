package com.madhusiri.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.madhusiri.app.data.database.AppDatabase
import com.madhusiri.app.data.database.HealthCheckEntity
import com.madhusiri.app.data.repository.HealthCheckRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HealthCheckViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: HealthCheckRepository

    private val _submitting = MutableStateFlow(false)
    val submitting: StateFlow<Boolean> = _submitting.asStateFlow()

    init {
        val dao = AppDatabase.getDatabase(application).healthCheckDao()
        repository = HealthCheckRepository(dao)
    }

    fun getHealthChecksForHive(hiveId: Int): Flow<List<HealthCheckEntity>> =
        repository.getHealthChecksForHive(hiveId)

    fun getLatestHealthCheck(hiveId: Int): Flow<HealthCheckEntity?> =
        repository.getLatestHealthCheck(hiveId)

    fun submitHealthCheck(
        hiveId: Int,
        healthStatus: String,
        honeyProductionKg: Double,
        queenPresent: Boolean,
        broodPattern: String?,
        pestIssues: String?,
        notes: String?
    ) {
        viewModelScope.launch {
            _submitting.value = true
            val check = HealthCheckEntity(
                hiveId = hiveId,
                healthStatus = healthStatus,
                honeyProductionKg = honeyProductionKg,
                queenPresent = queenPresent,
                broodPattern = broodPattern,
                pestIssues = pestIssues,
                notes = notes
            )
            repository.insert(check)
            _submitting.value = false
        }
    }
}
