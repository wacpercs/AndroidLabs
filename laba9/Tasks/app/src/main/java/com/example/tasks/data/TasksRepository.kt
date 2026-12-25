package com.example.tasks.data

import kotlinx.coroutines.flow.Flow

interface TasksRepository {
    fun getTasksForDate(dateMillis: Long): Flow<List<TaskEntity>>
    fun getTaskById(id: Int): Flow<TaskEntity?>
    suspend fun insertTask(task: TaskEntity)
    suspend fun updateTask(task: TaskEntity)
    suspend fun deleteTask(task: TaskEntity)
}

class OfflineTasksRepository(private val taskDao: TaskDao) : TasksRepository {
    override fun getTasksForDate(dateMillis: Long): Flow<List<TaskEntity>> =
        taskDao.getTasksForDate(dateMillis)

    override fun getTaskById(id: Int): Flow<TaskEntity?> = taskDao.getTaskById(id)
    override suspend fun insertTask(task: TaskEntity) = taskDao.insert(task)
    override suspend fun updateTask(task: TaskEntity) = taskDao.update(task)
    override suspend fun deleteTask(task: TaskEntity) = taskDao.delete(task)
}
