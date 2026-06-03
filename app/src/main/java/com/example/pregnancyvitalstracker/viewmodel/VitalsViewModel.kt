package com.example.pregnancyvitalstracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.pregnancyvitalstracker.data.VitalsDatabase
import com.example.pregnancyvitalstracker.data.VitalsEntity
import com.example.pregnancyvitalstracker.repository.VitalsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class VitalsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: VitalsRepository

    val allVitals: StateFlow<List<VitalsEntity>>

    init {
        val dao = VitalsDatabase.getDatabase(application).vitalsDao()
        repository = VitalsRepository(dao)
        allVitals = repository.allVitals.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )
    }

    fun addVitals(sys: Int, dia: Int, hr: Int, weight: Float, kicks: Int) {
        viewModelScope.launch {
            repository.insert(
                VitalsEntity(
                    systolicBP = sys,
                    diastolicBP = dia,
                    heartRate = hr,
                    weight = weight,
                    babyKicks = kicks
                )
            )
        }
    }
}