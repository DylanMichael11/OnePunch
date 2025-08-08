package com.example.onepunch.repository

import com.example.onepunch.data.Workout
import com.example.onepunch.data.WorkoutDao
import kotlinx.coroutines.flow.Flow

class WorkoutRepository(private val workoutDao: WorkoutDao) {

    // Expose the list of all workouts
    val allWorkouts: Flow<List<Workout>> = workoutDao.getAllWorkouts()

    // Insert a workout
    suspend fun insertWorkout(workout: Workout) {
        workoutDao.insertWorkout(workout)
    }

    // Delete a specific workout
    suspend fun deleteWorkout(workout: Workout) {
        workoutDao.deleteWorkout(workout)
    }

    // Delete all workouts
    suspend fun deleteAllWorkouts() {
        workoutDao.deleteAllWorkouts()
    }

    // Get workout count
    suspend fun getWorkoutCount(): Int {
        return workoutDao.getWorkoutCount()
    }

    // Get workout by ID
    suspend fun getWorkoutById(id: Int): Workout? {
        return workoutDao.getWorkoutById(id)
    }
}