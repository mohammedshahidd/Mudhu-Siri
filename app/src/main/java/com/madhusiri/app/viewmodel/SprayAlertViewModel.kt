package com.madhusiri.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.madhusiri.app.data.database.AppDatabase
import com.madhusiri.app.data.database.SprayAlertEntity
import com.madhusiri.app.data.repository.SprayAlertRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SprayAlertViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: SprayAlertRepository
    val activeAlerts: Flow<List<SprayAlertEntity>>
    val allAlerts: Flow<List<SprayAlertEntity>>

    private val _saving = MutableStateFlow(false)
    val saving: StateFlow<Boolean> = _saving.asStateFlow()

    init {
        val dao = AppDatabase.getDatabase(application).sprayAlertDao()
        repository = SprayAlertRepository(dao)
        activeAlerts = repository.getActiveAlerts()
        allAlerts = repository.getAllAlerts()
    }

    fun createSprayAlert(
        farmerName: String,
        latitude: Double,
        longitude: Double,
        pesticideName: String?,
        sprayDate: Long
    ) {
        viewModelScope.launch {
            _saving.value = true
            val alert = SprayAlertEntity(
                farmerName = farmerName,
                latitude = latitude,
                longitude = longitude,
                pesticideName = pesticideName,
                sprayDate = sprayDate
            )
            repository.insert(alert)
            _saving.value = false
        }
    }

    fun deactivateAlert(id: Int) {
        viewModelScope.launch {
            repository.deactivateAlert(id)
        }
    }

    fun deleteAlert(alert: SprayAlertEntity) {
        viewModelScope.launch {
            repository.delete(alert)
        }
    }
}
