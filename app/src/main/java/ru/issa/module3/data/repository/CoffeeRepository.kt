package ru.issa.module3.data.repository

import ru.issa.module3.data.local.TodoJsonDataSource
import ru.issa.module3.domain.model.TodoItem
import ru.issa.module3.domain.repository.TodoRepository

class CoffeeRepository(source: TodoJsonDataSource) : TodoRepository {
    private var steps = source.read().map {
        TodoItem(it.id, it.title, it.description, it.isCompleted)
    }

    override suspend fun getTodos() = steps

    override suspend fun toggleTodo(id: Int) {
        steps = steps.map { step ->
            if (step.id == id) step.copy(isCompleted = !step.isCompleted)
            else step
        }
    }
}
