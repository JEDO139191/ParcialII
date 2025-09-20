package com.example.parcial_iiapp

import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class Task(
    val nombre: String = "",
    val fecha: String = "",
    val responsable: String = ""
)

class TaskViewModel : ViewModel() {
    private val db = FirebaseFirestore.getInstance()

    private val _taskList = MutableStateFlow<List<Task>>(emptyList())
    val taskList: StateFlow<List<Task>> = _taskList

    init {
        fetchTasks()
    }

    private fun fetchTasks() {
        db.collection("tasks")
            .addSnapshotListener { snapshot, e ->
                if (e == null && snapshot != null) {
                    _taskList.value = snapshot.toObjects(Task::class.java)
                }
            }
    }

    fun addTask(nombre: String, fecha: String, responsable: String, onSuccess: () -> Unit) {
        val task = Task(nombre, fecha, responsable)
        db.collection("tasks")
            .add(task)
            .addOnSuccessListener { onSuccess() }
    }
}
