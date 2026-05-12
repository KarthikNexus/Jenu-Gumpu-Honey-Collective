package com.mindmatrix.jenugumpu

import android.app.Application
import androidx.room.Room
import com.mindmatrix.jenugumpu.data.AppDatabase

class JenuGumpuApplication : Application() {
    val database: AppDatabase by lazy {
        Room.databaseBuilder(
            this,
            AppDatabase::class.java,
            "jenu_gumpu_db"
        ).build()
    }
}
