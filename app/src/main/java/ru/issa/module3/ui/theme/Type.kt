package ru.issa.module3.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.*
import androidx.compose.ui.unit.sp
import ru.issa.module3.R

val commissioner = FontFamily(
    Font(R.font.commissioner_400),
    Font(R.font.commissioner_650, FontWeight.SemiBold)
)

fun style(size: Int, bold: Boolean = false) = TextStyle(
    fontFamily = commissioner,
    fontSize = size.sp,
    lineHeight = (size + 6).sp,
    fontWeight = if (bold) FontWeight.SemiBold else FontWeight.Normal
)

val CoffeeType = Typography(
    headlineMedium = style(26, true),
    titleLarge = style(21, true),
    titleMedium = style(16, true),
    bodyLarge = style(16),
    bodyMedium = style(14),
    labelLarge = style(14, true)
)
