package com.example.dementiatestapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

val SoftBlue = Color(0xFFE7F5FF)
val MemoryGreen = Color(0xFF3ECF8E)
val LightBlue = Color(0xFFDFF1FF)
val TextDark = Color(0xFF1A1F2B)

private val LightColors = lightColorScheme(
    primary = MemoryGreen,
    secondary = LightBlue,
    background = SoftBlue,
    surface = Color.White,
    onPrimary = Color.White,
    onSurface = TextDark,
    onBackground = TextDark
)

// IMPORTANT: Apply Poppins font to all text styles manually
private val AppTypography = Typography(
    bodyLarge = Typography().bodyLarge.copy(fontFamily = Poppins),
    bodyMedium = Typography().bodyMedium.copy(fontFamily = Poppins),
    bodySmall = Typography().bodySmall.copy(fontFamily = Poppins),
    titleLarge = Typography().titleLarge.copy(fontFamily = Poppins),
    titleMedium = Typography().titleMedium.copy(fontFamily = Poppins),
    titleSmall = Typography().titleSmall.copy(fontFamily = Poppins),
    headlineLarge = Typography().headlineLarge.copy(fontFamily = Poppins),
    headlineMedium = Typography().headlineMedium.copy(fontFamily = Poppins),
    headlineSmall = Typography().headlineSmall.copy(fontFamily = Poppins),
    labelLarge = Typography().labelLarge.copy(fontFamily = Poppins),
    labelMedium = Typography().labelMedium.copy(fontFamily = Poppins),
    labelSmall = Typography().labelSmall.copy(fontFamily = Poppins)
)

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = AppTypography,
        shapes = Shapes(
            small = RoundedCornerShape(12.dp),
            medium = RoundedCornerShape(20.dp),
            large = RoundedCornerShape(28.dp)
        ),
        content = content
    )
}
