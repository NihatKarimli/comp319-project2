package com.example.todo.data

import kotlinx.coroutines.flow.Flow

class TodoRepository(private val dao: TodoDao) {
    fun observeGroupsWithItems(): Flow<List<GroupWithItems>> = dao.observeGroupsWithItems()

    suspend fun addGroup(name: String): Long {
        val trimmed = name.trim()
        require(trimmed.isNotEmpty())
        return dao.insertGroup(TodoGroupEntity(name = trimmed))
    }

    suspend fun addItem(groupId: Long, title: String): Long {
        val trimmed = title.trim()
        require(trimmed.isNotEmpty())
        return dao.insertItem(TodoItemEntity(groupId = groupId, title = trimmed))
    }

    suspend fun setDone(item: TodoItemEntity, done: Boolean) {
        dao.updateItem(item.copy(isDone = done))
    }

    suspend fun deleteItem(itemId: Long) {
        dao.deleteItemById(itemId)
    }
}
