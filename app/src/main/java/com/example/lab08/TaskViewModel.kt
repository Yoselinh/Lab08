package com.example.lab08

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class TaskViewModel(private val dao: TaskDao) : ViewModel() {

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks

    // Estados adicionales para búsqueda y filtro
    private val _searchQuery = MutableStateFlow("")
    private val _filterCompleted = MutableStateFlow<Boolean?>(null) // null = todas

    init {
        viewModelScope.launch {
            loadTasks()
        }
    }

    // Cargar tareas aplicando búsqueda y filtro
    private suspend fun loadTasks() {
        val allTasks = dao.getAllTasks()
        val filteredTasks = allTasks.filter { task ->
            val matchesSearch = task.description.contains(_searchQuery.value, ignoreCase = true)
            val matchesFilter = _filterCompleted.value?.let { task.isCompleted == it } ?: true
            matchesSearch && matchesFilter
        }
        _tasks.value = filteredTasks
    }

    // Añadir nueva tarea
    fun addTask(description: String) {
        val newTask = Task(description = description)
        viewModelScope.launch {
            dao.insertTask(newTask)
            loadTasks()
        }
    }

    // Alternar estado completado
    fun toggleTaskCompletion(task: Task) {
        viewModelScope.launch {
            val updatedTask = task.copy(isCompleted = !task.isCompleted)
            dao.updateTask(updatedTask)
            loadTasks()
        }
    }

    // Editar descripción de tarea
    fun editTask(task: Task, newDescription: String) {
        viewModelScope.launch {
            val updatedTask = task.copy(description = newDescription)
            dao.updateTask(updatedTask)
            loadTasks()
        }
    }

    // Eliminar tarea individual
    fun deleteTask(task: Task) {
        viewModelScope.launch {
            dao.deleteTaskById(task.id)
            loadTasks()
        }
    }

    // Eliminar todas las tareas
    fun deleteAllTasks() {
        viewModelScope.launch {
            dao.deleteAllTasks()
            _tasks.value = emptyList()
        }
    }

    //  Actualizar búsqueda
    fun updateSearch(query: String) {
        viewModelScope.launch {
            _searchQuery.value = query
            loadTasks()
        }
    }

    // Actualizar filtro (true = completadas, false = pendientes, null = todas)
    fun updateFilter(showCompleted: Boolean?) {
        viewModelScope.launch {
            _filterCompleted.value = showCompleted
            loadTasks()
        }
    }
}