package com.madhusiri.app.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface HiveDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(hive: HiveEntity): Long

    @Update
    suspend fun update(hive: HiveEntity)

    @Delete
    suspend fun delete(hive: HiveEntity)

    @Query("SELECT * FROM hives ORDER BY createdAt DESC")
    fun getAllHives(): Flow<List<HiveEntity>>

    @Query("SELECT * FROM hives WHERE id = :hiveId")
    fun getHiveById(hiveId: Int): Flow<HiveEntity?>

    @Query("SELECT * FROM hives WHERE id = :hiveId")
    suspend fun getHiveByIdOnce(hiveId: Int): HiveEntity?

    @Query("SELECT COUNT(*) FROM hives")
    fun getTotalHiveCount(): Flow<Int>

    @Query("SELECT SUM(hiveCount) FROM hives")
    fun getTotalBeeColonies(): Flow<Int?>
}
