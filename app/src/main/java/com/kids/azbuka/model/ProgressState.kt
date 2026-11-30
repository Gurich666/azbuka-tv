package com.kids.azbuka.model

/**
 * Обезличенный прогресс ребёнка. Хранится только локально на устройстве.
 */
data class ProgressState(
    val learnedLetters: Set<Int> = emptySet(),
    val learnedNumbers: Set<Int> = emptySet(),
    val stars: Int = 0,
    val stickers: Set<String> = emptySet(),
    val gamesCompleted: Int = 0,
    val wordsBuilt: Set<String> = emptySet(),
    val totalSessionSeconds: Long = 0L
)
