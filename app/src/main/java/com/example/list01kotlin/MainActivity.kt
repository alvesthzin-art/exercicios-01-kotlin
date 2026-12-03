package com.example.list01kotlin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.list01kotlin.model.ExerciseModel
import com.example.list01kotlin.ui.screens.ExerciseDetailScreen
import com.example.list01kotlin.ui.screens.HomeScreen
import com.example.list01kotlin.ui.theme.List01KotlinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            List01KotlinTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    var selectedExercise by remember { mutableStateOf<ExerciseModel?>(null) }

                    if (selectedExercise == null) {
                        HomeScreen(
                            onSelectExercise = { exercise ->
                                selectedExercise = exercise
                            }
                        )
                    } else {
                        ExerciseDetailScreen(
                            exercise = selectedExercise!!,
                            onBack = {
                                selectedExercise = null
                            }
                        )
                    }
                }
            }
        }
    }
}
