package com.example.busschedule.database

import androidx.room.Dao
import androidx.room.Query
import com.example.busschedule.data.BusScheduleEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BusScheduleDao {

    @Query("SELECT * FROM Schedule ORDER BY arrival_time ASC")
    fun getAllSchedules(): Flow<List<BusScheduleEntity>>

    @Query("SELECT * FROM Schedule WHERE stop_name = :stopName ORDER BY arrival_time ASC")
    fun getSchedulesForStop(stopName: String): Flow<List<BusScheduleEntity>>
}