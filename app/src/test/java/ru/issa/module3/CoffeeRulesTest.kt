package ru.issa.module3

import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test
import ru.issa.module3.data.local.TodoJsonDataSource
import ru.issa.module3.data.repository.CoffeeRepository
import ru.issa.module3.domain.usecase.*
import java.io.File

class CoffeeRulesTest {
    private val source = TodoJsonDataSource {
        File("src/main/assets/todos.json").inputStream()
    }
    private val repository = CoffeeRepository(source)
    private val get = GetTodosUseCase(repository)
    private val change = ToggleTodoUseCase(repository)

    @Test fun threeSteps() = runBlocking {
        assertEquals(3, get().size)
        assertEquals(listOf(11, 22, 33), get().map { it.id })
    }

    @Test fun onlyGrindChanges() = runBlocking {
        val before = get()
        change(22)
        assertFalse(before[1].isCompleted)
        assertTrue(get()[1].isCompleted)
        assertEquals(before[0], get()[0])
        assertEquals(before[2], get()[2])
    }

    @Test fun twoClicksRestoreState() = runBlocking {
        val before = get()
        change(11)
        change(11)
        assertEquals(before, get())
    }

    @Test fun missingIdDoesNotChangeRecipe() = runBlocking {
        val before = get()
        change(404)
        assertEquals(before, get())
    }
}
