package com.example.parcial_iiapp

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Task.route
    ) {

        composable(Screen.Task.route) {
            val taskViewModel: TaskViewModel = viewModel()
            TaskScreen(navController = navController, viewModel = taskViewModel)
        }


        composable(Screen.NewTask.route) {
            val taskViewModel: TaskViewModel = viewModel()
            NewTaskScreen(navController = navController, viewModel = taskViewModel)
        }
    }
}
