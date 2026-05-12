package com.mindmatrix.jenugumpu.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mindmatrix.jenugumpu.data.dao.HoneyLogDao
import com.mindmatrix.jenugumpu.data.entity.HoneyLog

@Database(entities = [HoneyLog::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun honeyLogDao(): HoneyLogDao
}
