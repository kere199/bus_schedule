package com.example.busschedule

import android.app.Application
import com.example.busschedule.database.DefaultAppContainer

class BusScheduleApplication : Application() {
    lateinit var container: DefaultAppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
    }
}