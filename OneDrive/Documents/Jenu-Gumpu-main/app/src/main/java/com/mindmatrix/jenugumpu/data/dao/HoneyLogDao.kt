package com.mindmatrix.jenugumpu.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.mindmatrix.jenugumpu.data.entity.HoneyLog
import kotlinx.coroutines.flow.Flow

@Dao
interface HoneyLogDao {
    @Query("SELECT SUM(quantity) FROM honey_logs")
    fun getTotalQuantity(): Flow<Double?>

    @Insert
    suspend fun insert(honeyLog: HoneyLog)

    @Query("SELECT * FROM honey_logs")
    fun getAllLogs(): Flow<List<HoneyLog>>
}
