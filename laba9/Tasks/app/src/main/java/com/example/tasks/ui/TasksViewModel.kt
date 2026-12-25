package com.example.tasks.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.tasks.TasksApplication
import com.example.tasks.data.SortOrder
import com.example.tasks.data.TaskEntity
import com.example.tasks.data.TasksRepository
import com.example.tasks.data.UserPreferencesRepository
import com.example.tasks.data.todayStartMillis
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

data class TasksUiState(
    val selectedDateMillis: Long = todayStartMillis(),
    val sortOrder: SortOrder = SortOrder.DATE_ASC,
    val tasks: List<TaskEntity> = emptyList()
)

class TasksViewModel(
    private val tasksRepository: TasksRepository,
    private val userPreferencesRepository: UserPreferencesRepository
) : ViewModel() {

    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<TasksUiState> = userPreferencesRepository.userPreferencesFlow
        .flatMapLatest { prefs ->
            tasksRepository.getTasksForDate(prefs.selectedDateMillis).combine(
                userPreferencesRepository.userPreferencesFlow
            ) { tasks, latestPrefs ->
                val sorted = when (latestPrefs.sortOrder) {
                    SortOrder.DATE_ASC -> tasks.sortedBy { it.timeText }
                    SortOrder.DATE_DESC -> tasks.sortedByDescending { it.timeText }
                    SortOrder.ALPHA -> tasks.sortedBy { it.title.lowercase() }
                }
                TasksUiState(
                    selectedDateMillis = latestPrefs.selectedDateMillis,
                    sortOrder = latestPrefs.sortOrder,
                    tasks = sorted
                )
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = TasksUiState()
        )

    fun selectDate(dateMillis: Long) {
        viewModelScope.launch {
            userPreferencesRepository.saveSelectedDate(dateMillis)
        }
    }

    fun moveDateByDays(days: Int) {
        val current = uiState.value.selectedDateMillis
        val next = current + TimeUnit.DAYS.toMillis(days.toLong())
        selectDate(next)
    }

    fun setSortOrder(order: SortOrder) {
        viewModelScope.launch {
            userPreferencesRepository.saveSortOrder(order)
        }
    }

    fun saveTask(id: Int = 0, title: String, description: String, dateMillis: Long, timeText: String) {
        viewModelScope.launch {
            val task = TaskEntity(
                id = id,
                title = title,
                description = description,
                dateMillis = dateMillis,
                timeText = timeText
            )
            if (id == 0) {
                tasksRepository.insertTask(task)
            } else {
                tasksRepository.updateTask(task)
            }
        }
    }

    fun deleteTask(task: TaskEntity) {
        viewModelScope.launch {
            tasksRepository.deleteTask(task)
        }
    }

    fun getTaskById(id: Int) = tasksRepository.getTaskById(id)

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as TasksApplication
                TasksViewModel(
                    tasksRepository = app.container.tasksRepository,
                    userPreferencesRepository = app.container.userPreferencesRepository
                )
            }
        }
    }
}
