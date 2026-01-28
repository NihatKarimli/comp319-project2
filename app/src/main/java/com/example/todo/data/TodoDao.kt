package com.example.todo.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TodoDao {
    @Transaction
    @Query("SELECT * FROM todo_groups ORDER BY id ASC")
    fun observeGroupsWithItems(): Flow<List<GroupWithItems>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertGroup(group: TodoGroupEntity): Long

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertItem(item: TodoItemEntity): Long

    @Update
    suspend fun updateItem(item: TodoItemEntity)

    @Query("DELETE FROM todo_items WHERE id = :itemId")
    suspend fun deleteItemById(itemId: Long)
}
