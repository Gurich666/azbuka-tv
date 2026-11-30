package com.kids.azbuka.model

/**
 * Одна буква русского алфавита.
 * @param char       сама буква (например "А")
 * @param word       слово-ассоциация (например "арбуз")
 * @param emoji      простая иконка/эмодзи (например "🍉")
 * @param soundText  текст, который озвучивается для звука буквы
 * @param phraseText фраза "буква — слово" для озвучки
 */
data class Letter(
    val index: Int,
    val char: String,
    val word: String,
    val emoji: String,
    val soundText: String,
    val phraseText: String
)
