package com.kids.azbuka.model

/**
 * Варианты ограничения времени игры. minutes == 0 — без ограничения.
 */
data class TimeLimitConfig(
    val minutes: Int,
    val label: String
) {
    companion object {
        val OPTIONS = listOf(
            TimeLimitConfig(0, "Без ограничения"),
            TimeLimitConfig(5, "5 минут"),
            TimeLimitConfig(10, "10 минут"),
            TimeLimitConfig(15, "15 минут"),
            TimeLimitConfig(20, "20 минут"),
            TimeLimitConfig(30, "30 минут")
        )

        fun labelFor(minutes: Int): String =
            OPTIONS.firstOrNull { it.minutes == minutes }?.label ?: "$minutes минут"
    }
}
