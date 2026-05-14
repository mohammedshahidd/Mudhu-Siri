package com.madhusiri.app.data.repository

import com.madhusiri.app.data.database.HiveDao
import com.madhusiri.app.data.database.HiveEntity
import kotlinx.coroutines.flow.Flow

class HiveRepository(private val dao: HiveDao) {

    fun getAllHives(): Flow<List<HiveEntity>> = dao.getAllHives()

    fun getHiveById(hiveId: Int): Flow<HiveEntity?> = dao.getHiveById(hiveId)

    suspend fun getHiveByIdOnce(hiveId: Int): HiveEntity? = dao.getHiveByIdOnce(hiveId)

    suspend fun insert(hive: HiveEntity): Long = dao.insert(hive)

    suspend fun update(hive: HiveEntity) = dao.update(hive)

    suspend fun delete(hive: HiveEntity) = dao.delete(hive)

    fun getTotalHiveCount(): Flow<Int> = dao.getTotalHiveCount()

    fun getTotalBeeColonies(): Flow<Int?> = dao.getTotalBeeColonies()
}
