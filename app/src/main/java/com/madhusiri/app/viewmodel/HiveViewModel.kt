package com.madhusiri.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.madhusiri.app.data.database.AppDatabase
import com.madhusiri.app.data.database.HiveEntity
import com.madhusiri.app.data.repository.HiveRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HiveViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: HiveRepository
    val allHives: Flow<List<HiveEntity>>

    private val _saving = MutableStateFlow(false)
    val saving: StateFlow<Boolean> = _saving.asStateFlow()

    init {
        val dao = AppDatabase.getDatabase(application).hiveDao()
        repository = HiveRepository(dao)
        allHives = repository.getAllHives()
    }

    fun getHiveById(hiveId: Int): Flow<HiveEntity?> = repository.getHiveById(hiveId)

    fun addHive(
        ownerName: String,
        hiveLabel: String,
        latitude: Double,
        longitude: Double,
        hiveCount: Int,
        notes: String?
    ) {
        viewModelScope.launch {
            _saving.value = true
            val hive = HiveEntity(
                ownerName = ownerName,
                hiveLabel = hiveLabel,
                latitude = latitude,
                longitude = longitude,
                hiveCount = hiveCount,
                notes = notes
            )
            repository.insert(hive)
            _saving.value = false
        }
    }

    fun updateHive(hive: HiveEntity) {
        viewModelScope.launch {
            repository.update(hive)
        }
    }

    fun deleteHive(hive: HiveEntity) {
        viewModelScope.launch {
            repository.delete(hive)
        }
    }
}
