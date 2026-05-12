package com.mindmatrix.jenugumpu.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mindmatrix.jenugumpu.data.dao.HoneyLogDao
import com.mindmatrix.jenugumpu.data.entity.HoneyLog
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class HoneyViewModel(private val honeyLogDao: HoneyLogDao) : ViewModel() {

    val allLogs: Flow<List<HoneyLog>> = honeyLogDao.getAllLogs()
    val totalQuantity: Flow<Double?> = honeyLogDao.getTotalQuantity()

    fun insertLog(honeyLog: HoneyLog) {
        viewModelScope.launch {
            honeyLogDao.insert(honeyLog)
        }
    }
}

class HoneyViewModelFactory(private val honeyLogDao: HoneyLogDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HoneyViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HoneyViewModel(honeyLogDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
