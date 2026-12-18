package ru.issa.module3

import android.graphics.Canvas
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import android.graphics.Bitmap
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], qualifiers = "w390dp-h820dp-port-xhdpi")
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class CoffeeUiTest {
    @get:Rule val ui = createAndroidComposeRule<MainActivity>()

    private fun shot(name: String) {
        ui.waitForIdle()
        val image = ui.runOnIdle {
            val view = ui.activity.findViewById<android.view.View>(android.R.id.content)
            Bitmap.createBitmap(view.width, view.height, Bitmap.Config.ARGB_8888)
                .also { view.draw(Canvas(it)) }
        }
        val folder = File("build/screens").apply { mkdirs() }
        File(folder, "$name.png").outputStream().use {
            check(image.compress(Bitmap.CompressFormat.PNG, 100, it))
        }
    }

    @Test fun showsThreeSteps() {
        listOf("Подготовить фильтр", "Смолоть зерно", "Заварить кофе").forEach {
            ui.onNodeWithText(it).assertIsDisplayed()
        }
        shot("home")
    }

    @Test fun checkChangesProgress() {
        ui.onNodeWithTag("check-22").assertIsOff().performClick()
        ui.onNodeWithTag("check-22").assertIsOn()
        ui.onNodeWithText("Готово 2 из 3").assertIsDisplayed()
        shot("checked")
    }

    @Test fun detailsAndBack() {
        ui.onNodeWithText("Смолоть зерно").performClick()
        ui.onNodeWithText("Ещё не выполнено").assertIsDisplayed()
        shot("detail")
        ui.onNodeWithText("Назад").performClick()
        ui.onNodeWithText("Рецепт").assertIsDisplayed()
    }

    @Test fun portionsSurviveRecreation() {
        repeat(2) { ui.onNodeWithTag("plus").performClick() }
        ui.onNodeWithText("45 г кофе  ·  750 г воды").assertIsDisplayed()
        shot("three")
        ui.activityRule.scenario.recreate()
        ui.onNodeWithText("Порций: 3").assertIsDisplayed()
        shot("restored")
        ui.onNodeWithText("Сброс").performClick()
        ui.onNodeWithText("Порций: 1").assertIsDisplayed()
    }

    @Test fun guideScrolls() {
        ui.onNodeWithText("Способы заваривания").performClick()
        ui.onNodeWithText("Воронка").assertIsDisplayed()
        shot("guide")
        ui.onNodeWithTag("guide").performScrollToIndex(8)
        ui.onNodeWithText("Заваривание в чашке").assertIsDisplayed()
        shot("end")
    }

    @Test @Config(qualifiers = "w960dp-h680dp-land-xhdpi")
    fun wideLayout() {
        ui.onNodeWithText("Смолоть зерно").performClick()
        ui.onNodeWithText("Ещё не выполнено").assertIsDisplayed()
        ui.onNodeWithText("Заварить кофе").assertIsDisplayed()
        shot("wide")
    }
}
