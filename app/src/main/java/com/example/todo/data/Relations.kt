package com.example.todo.data

import androidx.room.Embedded
import androidx.room.Relation

data class GroupWithItems(
    @Embedded val group: TodoGroupEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "group_id"
    )
    val items: List<TodoItemEntity>
)
