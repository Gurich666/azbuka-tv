package com.kids.azbuka.model

/**
 * Настройки приложения. Сохраняются через DataStore.
 */
data class AppSettings(
    val voiceEnabled: Boolean = true,
    val soundEnabled: Boolean = true,
    val rangeMin: Int = 1,
    val rangeMax: Int = 10,
    val themeMode: ThemeMode = ThemeMode.AUTO,
    val timeLimitMinutes: Int = 0
)

enum class ThemeMode(val label: String, val emoji: String) {
    AUTO("Автоматически", "🔄"),
    ANIMALS("Животные", "🐻"),
    CARS("Машинки", "🚗"),
    PRINCESSES("Принцессы", "👑"),
    VILLAGE("Деревенская", "🐄"),
    FIXED("Один фон", "🖼️")
}
