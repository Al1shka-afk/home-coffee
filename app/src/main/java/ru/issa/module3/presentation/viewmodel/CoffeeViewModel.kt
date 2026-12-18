package ru.issa.module3.presentation.viewmodel

import android.app.Application
import androidx.lifecycle.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import ru.issa.module3.data.local.TodoJsonDataSource
import ru.issa.module3.data.repository.CoffeeRepository
import ru.issa.module3.domain.model.TodoItem
import ru.issa.module3.domain.usecase.*

class CoffeeViewModel(app: Application, private val state: SavedStateHandle) :
    AndroidViewModel(app) {
    private val source = TodoJsonDataSource { app.assets.open("todos.json") }
    private val repository = CoffeeRepository(source)
    private val load = GetTodosUseCase(repository)
    private val toggle = ToggleTodoUseCase(repository)
    val steps = MutableStateFlow<List<TodoItem>>(emptyList())
    val cups = state.getStateFlow("cups", 1)

    init { viewModelScope.launch { steps.value = load() } }

    fun change(id: Int) = viewModelScope.launch {
        toggle(id)
        steps.value = load()
    }

    fun addCup() { state["cups"] = cups.value + 1 }
    fun reset() { state["cups"] = 1 }
}
