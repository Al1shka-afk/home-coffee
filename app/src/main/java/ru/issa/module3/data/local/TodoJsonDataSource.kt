package ru.issa.module3.data.local

import com.google.gson.Gson
import ru.issa.module3.data.model.TodoItemDto
import java.io.InputStream

class TodoJsonDataSource(private val open: () -> InputStream) {
    fun read(): List<TodoItemDto> {
        val steps = open().bufferedReader().use {
            Gson().fromJson(it, Array<TodoItemDto>::class.java).toList()
        }
        require(steps.map { it.id }.distinct().size == steps.size)
        require(steps.all { it.title.isNotBlank() && it.description.isNotBlank() })
        return steps
    }
}
