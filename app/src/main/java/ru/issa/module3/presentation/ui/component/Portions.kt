package ru.issa.module3.presentation.ui.component

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun Portions(cups: Int, add: () -> Unit, reset: () -> Unit) {
    Card(shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.onBackground,
            contentColor = MaterialTheme.colorScheme.surface)) {
        Column(Modifier.fillMaxWidth().padding(20.dp)) {
            Text("ВОРОНКА   /   1 : 16,7", style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primaryContainer)
            Spacer(Modifier.height(8.dp))
            Text("${cups * 15} г кофе  ·  ${cups * 250} г воды",
                style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(14.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Порций: $cups", Modifier.weight(1f).testTag("cups"))
                TextButton(onClick = reset) {
                    Text("Сброс", color = MaterialTheme.colorScheme.primaryContainer)
                }
                FilledTonalButton(onClick = add, modifier = Modifier.testTag("plus")) {
                    Text("+ 1")
                }
            }
        }
    }
}
