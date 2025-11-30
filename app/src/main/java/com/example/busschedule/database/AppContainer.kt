package com.example.busschedule.database

import android.content.Context

interface AppContainer {
    val busScheduleDao: BusScheduleDao
}

class DefaultAppContainer(private val context: Context) : AppContainer {
    override val busScheduleDao: BusScheduleDao by lazy {
        AppDatabase.getDatabase(context).busScheduleDao()
    }
}