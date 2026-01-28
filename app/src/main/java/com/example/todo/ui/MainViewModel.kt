package com.example.todo.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todo.data.GroupWithItems
import com.example.todo.data.TodoItemEntity
import com.example.todo.data.TodoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

data class MainUiState(
    val groups: List<GroupWithItems> = emptyList()
)

class MainViewModel(private val repo: TodoRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repo.observeGroupsWithItems().collectLatest { list ->
                _uiState.value = MainUiState(groups = list)
            }
        }
    }

    fun addGroup(name: String, onDone: () -> Unit = {}) {
        viewModelScope.launch {
            runCatching { repo.addGroup(name) }.onSuccess { onDone() }
        }
    }

    fun addItem(groupId: Long, title: String, onDone: () -> Unit = {}) {
        viewModelScope.launch {
            runCatching { repo.addItem(groupId, title) }.onSuccess { onDone() }
        }
    }

    fun setDone(item: TodoItemEntity, done: Boolean) {
        viewModelScope.launch {
            repo.setDone(item, done)
        }
    }

    fun deleteItem(itemId: Long) {
        viewModelScope.launch {
            repo.deleteItem(itemId)
        }
    }
}
