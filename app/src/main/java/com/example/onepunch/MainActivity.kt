package com.example.onepunch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.onepunch.data.AppDatabase
import com.example.onepunch.repository.WorkoutRepository
import com.example.onepunch.ui.theme.OnePunchTheme
import com.example.onepunch.ui.theme.WorkoutScreen
import com.example.onepunch.viewmodel.WorkoutViewModel
import com.example.onepunch.viewmodel.WorkoutViewModelFactory

class MainActivity : ComponentActivity() {

    private val database by lazy { AppDatabase.getDatabase(this) }
    private val repository by lazy { WorkoutRepository(database.workoutDao()) }
    private val viewModelFactory by lazy { WorkoutViewModelFactory(repository) }

    private val workoutViewModel: WorkoutViewModel by viewModels { viewModelFactory }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            OnePunchTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    WorkoutScreen(viewModel = workoutViewModel)
                }
            }
        }
    }
}