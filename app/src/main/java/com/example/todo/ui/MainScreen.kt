package com.example.todo.ui

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todo.data.GroupWithItems
import com.example.todo.data.TodoItemEntity
import com.example.todo.ui.components.AddGroupColumn
import com.example.todo.ui.components.AddGroupDialog
import com.example.todo.ui.components.AddItemDialog
import com.example.todo.ui.components.ConfirmDeleteDialog
import com.example.todo.ui.components.GroupColumn

@Composable
fun MainScreen(vm: MainViewModel) {
    val state by vm.uiState.collectAsState()

    var showAddGroup by remember { mutableStateOf(false) }
    var addItemTarget by remember { mutableStateOf<GroupWithItems?>(null) }
    var deleteTarget by remember { mutableStateOf<TodoItemEntity?>(null) }

    val hScroll = rememberScrollState()

    Row(
        modifier = Modifier
            .fillMaxSize()
            .horizontalScroll(hScroll)
            .padding(horizontal = 10.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        state.groups.forEach { group ->
            GroupColumn(
                group = group,
                onAddItem = { addItemTarget = group },
                onToggle = { item, done -> vm.setDone(item, done) },
                onLongPressDelete = { item -> deleteTarget = item }
            )
        }

        AddGroupColumn(onClick = { showAddGroup = true })
    }

    if (showAddGroup) {
        AddGroupDialog(
            onDismiss = { showAddGroup = false },
            onAdd = { name ->
                vm.addGroup(name) { showAddGroup = false }
            }
        )
    }

    val addGroup = addItemTarget
    if (addGroup != null) {
        AddItemDialog(
            groupName = addGroup.group.name,
            onDismiss = { addItemTarget = null },
            onAdd = { title ->
                vm.addItem(addGroup.group.id, title) { addItemTarget = null }
            }
        )
    }

    val del = deleteTarget
    if (del != null) {
        ConfirmDeleteDialog(
            title = del.title,
            onDismiss = { deleteTarget = null },
            onConfirm = {
                vm.deleteItem(del.id)
                deleteTarget = null
            }
        )
    }
}
