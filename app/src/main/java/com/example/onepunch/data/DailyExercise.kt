package com.example.onepunch.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class DailyExercise(val name: String, val goal: Int) {
    var progress by mutableStateOf(0)
}
