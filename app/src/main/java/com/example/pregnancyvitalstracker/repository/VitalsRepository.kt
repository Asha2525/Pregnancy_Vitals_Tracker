package com.example.pregnancyvitalstracker.repository

import com.example.pregnancyvitalstracker.data.VitalsDao
import com.example.pregnancyvitalstracker.data.VitalsEntity
import kotlinx.coroutines.flow.Flow

class VitalsRepository(private val dao: VitalsDao) {

    val allVitals: Flow<List<VitalsEntity>> = dao.getAllVitals()

    suspend fun insert(vitals: VitalsEntity) {
        dao.insertVitals(vitals)
    }
}