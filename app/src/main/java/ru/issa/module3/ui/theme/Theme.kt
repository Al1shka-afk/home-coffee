package ru.issa.module3.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import android.app.Activity

@Composable
fun CoffeeTheme(content: @Composable () -> Unit) {
    val window = (LocalView.current.context as? Activity)?.window
    window?.statusBarColor = Roast.onBackground.toArgb()
    window?.navigationBarColor = Roast.onBackground.toArgb()
    MaterialTheme(
        colorScheme = Roast,
        typography = CoffeeType,
        shapes = CoffeeShapes
    ) {
        Surface(color = Roast.background, content = content)
    }
}
