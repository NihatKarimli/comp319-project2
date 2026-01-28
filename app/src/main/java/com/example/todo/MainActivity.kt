package com.example.todo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todo.data.AppDatabase
import com.example.todo.data.TodoRepository
import com.example.todo.ui.MainScreen
import com.example.todo.ui.MainViewModel
import com.example.todo.ui.MainViewModelFactory
import com.example.todo.ui.theme.ToDoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = AppDatabase.get(this)
        val repo = TodoRepository(db.todoDao())
        val factory = MainViewModelFactory(repo)

        setContent {
            ToDoTheme {
                val vm: MainViewModel = viewModel(factory = factory)
                MainScreen(vm = vm)
            }
        }
    }
}
