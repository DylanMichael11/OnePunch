package com.example.onepunchapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workouts")
data class Workout(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val pushUps: Int,
    val sitUps: Int,
    val squats: Int,
    val runMeters: Int,
    val duration: Long, // workout duration in seconds
    val timestamp: Long = System.currentTimeMillis()
)