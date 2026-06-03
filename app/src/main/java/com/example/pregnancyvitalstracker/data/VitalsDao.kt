package com.example.pregnancyvitalstracker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface VitalsDao {

    @Insert
    suspend fun insertVitals(vitals: VitalsEntity)

    @Query("SELECT * FROM vitals_table ORDER BY timestamp DESC")
    fun getAllVitals(): Flow<List<VitalsEntity>>
}