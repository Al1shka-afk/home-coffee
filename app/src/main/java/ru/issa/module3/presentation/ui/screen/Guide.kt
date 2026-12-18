package ru.issa.module3.presentation.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import ru.issa.module3.R

data class Method(val title: String, val hint: String, val image: Int)

val methods = listOf(
    Method("Воронка", "Лейте воду тонкой струёй от центра по кругу.", R.drawable.filter),
    Method("Френч-пресс", "Через четыре минуты плавно опустите поршень.", R.drawable.press),
    Method("Турка", "Используйте очень мелкий помол. Снимите турку при подъёме пенки.", R.drawable.pot),
    Method("Кемекс", "Разверните плотную сторону фильтра к носику.", R.drawable.chemex),
    Method("Гейзерная кофеварка", "Не утрамбовывайте кофе в корзине.", R.drawable.moka),
    Method("Аэропресс", "Нажимайте на поршень медленно и равномерно.", R.drawable.aero),
    Method("Эспрессо", "Распределите кофе в корзине перед темперовкой.", R.drawable.cup),
    Method("Колд-брю", "Оставьте кофе в холодной воде на ночь в холодильнике.", R.drawable.ice),
    Method("Заваривание в чашке", "Дайте гуще осесть перед первым глотком.", R.drawable.mug)
)

@Composable
fun Guide(back: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        TextButton(onClick = back) { Text("Назад") }
        Text("Способы заваривания", style = MaterialTheme.typography.titleLarge)
        LazyColumn(Modifier.testTag("guide"), contentPadding = PaddingValues(vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(methods, key = { it.title }) { method ->
                Card(colors = CardDefaults.cardColors(MaterialTheme.colorScheme.surface)) {
                    Row(Modifier.fillMaxWidth().padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Image(painterResource(method.image), method.title, Modifier.size(72.dp))
                        Column(Modifier.padding(start = 14.dp)) {
                            Text(method.title, style = MaterialTheme.typography.titleMedium)
                            Text(method.hint, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}
