package ru.issa.module3.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import ru.issa.module3.presentation.viewmodel.CoffeeViewModel
import ru.issa.module3.presentation.ui.screen.*

@Composable
fun CoffeeNav(width: WindowWidthSizeClass, model: CoffeeViewModel = viewModel()) {
    val nav = rememberNavController()
    val steps by model.steps.collectAsState()
    val cups by model.cups.collectAsState()
    var selected by rememberSaveable { mutableIntStateOf(11) }
    val wide = when (width) {
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> true
        else -> false
    }
    NavHost(nav, startDestination = "Home", modifier = Modifier.fillMaxSize()) {
        composable("Home") {
            Row(Modifier.fillMaxSize()) {
                Box(Modifier.weight(1f)) {
                    TodoListScreen(steps, cups, model::addCup, model::reset,
                        select = { id ->
                            selected = id
                            if (!wide) nav.navigate("Details/$id")
                        },
                        toggle = { model.change(it) },
                        guide = { nav.navigate("Guide") },
                        active = if (wide) selected else null)
                }
                if (wide) Box(Modifier.weight(1f)) {
                    steps.find { it.id == selected }?.let { TodoDetailScreen(it, null) }
                }
            }
        }
        composable("Details/{id}") { entry ->
            val id = entry.arguments?.getString("id")?.toIntOrNull()
            steps.find { it.id == id }?.let { step ->
                TodoDetailScreen(step) { nav.popBackStack() }
            }
        }
        composable("Guide") { Guide { nav.popBackStack() } }
    }
}
