package com.example.busschedule.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.busschedule.BusScheduleApplication
import com.example.busschedule.data.BusScheduleEntity
import com.example.busschedule.database.BusScheduleDao
import kotlinx.coroutines.flow.Flow

class BusScheduleViewModel(private val dao: BusScheduleDao) : ViewModel() {

    fun getFullSchedule(): Flow<List<BusScheduleEntity>> =
        dao.getAllSchedules()

    fun getScheduleFor(stopName: String): Flow<List<BusScheduleEntity>> =
        dao.getSchedulesForStop(stopName)

    companion object {
        val factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as BusScheduleApplication
                BusScheduleViewModel(application.container.busScheduleDao)
            }
        }
    }
}