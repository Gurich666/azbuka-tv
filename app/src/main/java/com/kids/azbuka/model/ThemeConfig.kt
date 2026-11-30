package com.kids.azbuka.model

import androidx.compose.ui.graphics.Color

/**
 * Визуальная конфигурация темы (фон, цвета, декор).
 */
data class ThemeConfig(
    val id: String,
    val name: String,
    val primary: Color,
    val secondary: Color,
    val surface: Color,
    val onSurface: Color,
    val backgroundTop: Color,
    val backgroundBottom: Color,
    val focus: Color,
    val decorations: List<String>
)
