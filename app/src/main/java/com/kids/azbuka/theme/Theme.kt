package com.kids.azbuka.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import com.kids.azbuka.LocalAppContainer
import com.kids.azbuka.model.AppSettings
import com.kids.azbuka.model.ThemeConfig
import com.kids.azbuka.model.ThemeMode

/**
 * Текущая тема, доступная компонентам.
 */
val LocalThemeConfig = staticCompositionLocalOf<ThemeConfig> { ThemeCatalog.fixed }

/**
 * Каталог тем оформления. Без заимствованных персонажей —
 * только оригинальные цвета и эмодзи.
 */
object ThemeCatalog {

    val animals = ThemeConfig(
        id = "animals", name = "Животные",
        primary = Color(0xFF66BB6A), secondary = Color(0xFFFFA726),
        surface = Color(0xFFFFF8E1), onSurface = Color(0xFF3E2723),
        backgroundTop = Color(0xFFB2DFDB), backgroundBottom = Color(0xFFE8F5E9),
        focus = Color(0xFFFFD54F),
        decorations = listOf("🐻", "🦊", "🐰", "🐼", "🦁", "🐨")
    )

    val cars = ThemeConfig(
        id = "cars", name = "Машинки",
        primary = Color(0xFF42A5F5), secondary = Color(0xFFEF5350),
        surface = Color(0xFFECEFF1), onSurface = Color(0xFF263238),
        backgroundTop = Color(0xFF90CAF9), backgroundBottom = Color(0xFFE3F2FD),
        focus = Color(0xFFFFCA28),
        decorations = listOf("🚗", "🚕", "🚙", "🚌", "🚓", "🚜")
    )

    val princesses = ThemeConfig(
        id = "princesses", name = "Принцессы",
        primary = Color(0xFFAB47BC), secondary = Color(0xFFEC407A),
        surface = Color(0xFFFCE4EC), onSurface = Color(0xFF4A148C),
        backgroundTop = Color(0xFFE1BEE7), backgroundBottom = Color(0xFFF8BBD0),
        focus = Color(0xFFFFD740),
        decorations = listOf("👑", "⭐", "🦄", "🌸", "💖", "🦋")
    )

    val village = ThemeConfig(
        id = "village", name = "Деревенская",
        primary = Color(0xFFFFB300), secondary = Color(0xFF8D6E63),
        surface = Color(0xFFFFF8E1), onSurface = Color(0xFF3E2723),
        backgroundTop = Color(0xFFFFE082), backgroundBottom = Color(0xFFDCEDC8),
        focus = Color(0xFF8BC34A),
        decorations = listOf("🐄", "🐔", "🌻", "🐓", "🌾", "🐑")
    )

    val fixed = ThemeConfig(
        id = "fixed", name = "Один фон",
        primary = Color(0xFF29B6F6), secondary = Color(0xFFFFB74D),
        surface = Color(0xFFECEFF1), onSurface = Color(0xFF37474F),
        backgroundTop = Color(0xFFB3E5FC), backgroundBottom = Color(0xFFE1F5FE),
        focus = Color(0xFFFFD54F),
        decorations = listOf("⭐", "☁️", "☀️", "🌈", "🎈", "🌸")
    )

    /**
     * Выбирает тему. В режиме AUTO тема меняется по дню года
     * (плавная смена при каждом запуске, без пугающих эффектов).
     */
    fun resolve(mode: ThemeMode): ThemeConfig {
        if (mode != ThemeMode.AUTO) {
            return when (mode) {
                ThemeMode.ANIMALS -> animals
                ThemeMode.CARS -> cars
                ThemeMode.PRINCESSES -> princesses
                ThemeMode.VILLAGE -> village
                ThemeMode.FIXED -> fixed
                else -> fixed
            }
        }
        val day = java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_YEAR)
        return when (day % 4) {
            0 -> animals
            1 -> cars
            2 -> princesses
            else -> village
        }
    }
}

private fun ThemeConfig.toColorScheme() = lightColorScheme(
    primary = primary,
    secondary = secondary,
    surface = surface,
    onSurface = onSurface,
    background = backgroundTop,
    onBackground = onSurface,
    surfaceVariant = surface,
    onPrimary = Color.White,
    onSecondary = Color.White
)

/**
 * Общая тема приложения. Читает настройки и применяет тему + фон.
 */
@Composable
fun AppTheme(content: @Composable () -> Unit) {
    val container = LocalAppContainer.current
    val settings by container.settingsRepository.settings.collectAsState(initial = AppSettings())
    val config = ThemeCatalog.resolve(settings.themeMode)

    CompositionLocalProvider(LocalThemeConfig provides config) {
        MaterialTheme(
            colorScheme = config.toColorScheme(),
            typography = Typography(),
        ) {
            ThemedBackground(config) {
                content()
            }
        }
    }
}
