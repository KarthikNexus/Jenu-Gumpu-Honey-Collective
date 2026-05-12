package com.mindmatrix.jenugumpu.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "honey_logs")
data class HoneyLog(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val batchID: String,
    val date: String,
    val location: String,
    val quantity: Double,
    val floralSource: String,
    val moistureContent: Double
)
