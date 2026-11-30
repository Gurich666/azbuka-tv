package com.kids.azbuka.model

/**
 * Одно число для изучения.
 * @param value       число (1..100)
 * @param word        число словом ("три")
 * @param emoji       эмодзи предметов для счёта ("🍎")
 * @param itemsPhrase фраза с предметами ("три яблока")
 */
data class NumberItem(
    val value: Int,
    val word: String,
    val emoji: String,
    val itemsPhrase: String
)
