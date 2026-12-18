package ru.issa.module3

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.windowsizeclass.*
import ru.issa.module3.navigation.CoffeeNav
import ru.issa.module3.ui.theme.CoffeeTheme

class MainActivity : ComponentActivity() {
    private val tag = "CoffeeActivity"

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(tag, "onCreate")
        setContent {
            val width = calculateWindowSizeClass(this).widthSizeClass
            CoffeeTheme { CoffeeNav(width) }
        }
    }

    override fun onStart() { super.onStart(); Log.d(tag, "onStart") }
    override fun onResume() { super.onResume(); Log.d(tag, "onResume") }
    override fun onPause() { Log.d(tag, "onPause"); super.onPause() }
    override fun onStop() { Log.d(tag, "onStop"); super.onStop() }
    override fun onDestroy() { Log.d(tag, "onDestroy"); super.onDestroy() }
}
