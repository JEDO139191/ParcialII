package com.example.parcial_iiapp

sealed class Screen(val route: String) {

    object Task : Screen("TaskScreen")
    object NewTask : Screen("NewTaskScreen")

}