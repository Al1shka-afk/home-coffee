package ru.issa.module3.presentation.ui.screen

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import ru.issa.module3.domain.model.TodoItem
import ru.issa.module3.presentation.ui.component.Portions

@Composable
fun TodoListScreen(steps: List<TodoItem>, cups: Int, add: () -> Unit,
    reset: () -> Unit, select: (Int) -> Unit, toggle: (Int) -> Unit,
    guide: () -> Unit, active: Int?) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Домашняя кофейня", style = MaterialTheme.typography.headlineMedium)
        Portions(cups, add, reset)
        Spacer(Modifier.height(2.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Рецепт", Modifier.weight(1f), style = MaterialTheme.typography.titleLarge)
            Text("Готово ${steps.count { it.isCompleted }} из ${steps.size}",
                color = MaterialTheme.colorScheme.secondary)
        }
        steps.forEach { step ->
            val fill = if (active == step.id) MaterialTheme.colorScheme.secondaryContainer
                else MaterialTheme.colorScheme.surface
            Card(colors = CardDefaults.cardColors(containerColor = fill)) {
                Row(Modifier.fillMaxWidth().clickable { select(step.id) }
                    .padding(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(step.isCompleted, { toggle(step.id) },
                        Modifier.testTag("check-${step.id}"),
                        colors = CheckboxDefaults.colors(checkedColor = MaterialTheme.colorScheme.secondary))
                    Text(step.title, Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
                    Text("›", Modifier.padding(end = 14.dp), style = MaterialTheme.typography.titleLarge)
                }
            }
        }
        Button(onClick = guide, modifier = Modifier.fillMaxWidth().height(48.dp)) {
            Text("Способы заваривания")
        }
    }
}

@Composable
fun TodoDetailScreen(step: TodoItem, back: (() -> Unit)?) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())
        .padding(22.dp).testTag("detail"), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        if (back != null) OutlinedButton(onClick = back) { Text("Назад") }
        Text("РЕЦЕПТ   /   ВОРОНКА", color = MaterialTheme.colorScheme.primary)
        Text(step.title, style = MaterialTheme.typography.headlineMedium)
        Text(step.description, style = MaterialTheme.typography.bodyLarge)
        Surface(shape = MaterialTheme.shapes.small,
            color = MaterialTheme.colorScheme.secondaryContainer) {
            Text(if (step.isCompleted) "Выполнено" else "Ещё не выполнено",
                Modifier.padding(12.dp), style = MaterialTheme.typography.titleMedium)
        }
    }
}
