package com.example.onepunch.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.onepunch.data.Workout
import com.example.onepunch.repository.WorkoutRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.launch

class WorkoutViewModel(private val repository: WorkoutRepository) : ViewModel() {

    // Expose workout history from repository
    val workoutHistory: StateFlow<List<Workout>> = repository.allWorkouts
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun saveWorkout(pushUps: Int, sitUps: Int, squats: Int, runMeters: Int, duration: Long) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val workout = Workout(
                    pushUps = pushUps,
                    sitUps = sitUps,
                    squats = squats,
                    runMeters = runMeters,
                    duration = duration
                )
                repository.insertWorkout(workout)
            } catch (e: Exception) {
                // Handle error
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun deleteWorkout(workout: Workout) {
        viewModelScope.launch {
            repository.deleteWorkout(workout)
        }
    }

    fun clearAllWorkouts() {
        viewModelScope.launch {
            repository.deleteAllWorkouts()
        }
    }

    fun getWorkoutCount(): StateFlow<Int> {
        val countFlow = MutableStateFlow(0)
        viewModelScope.launch {
            countFlow.value = repository.getWorkoutCount()
        }
        return countFlow.asStateFlow()
    }
}

