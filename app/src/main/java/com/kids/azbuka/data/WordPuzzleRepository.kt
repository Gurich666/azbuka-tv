package com.kids.azbuka.data

import com.kids.azbuka.model.WordPuzzleItem

/**
 * Слова для игры "Собери слово по картинке".
 * Слова очень простые, по 3 буквы, с тремя буквами-обманками.
 */
class WordPuzzleRepository {

    private val words: List<WordPuzzleItem> = listOf(
        WordPuzzleItem("кот", "🐱", listOf("К", "О", "Т"), listOf("А", "М", "С")),
        WordPuzzleItem("дом", "🏠", listOf("Д", "О", "М"), listOf("А", "С", "К")),
        WordPuzzleItem("сок", "🧃", listOf("С", "О", "К"), listOf("А", "М", "Т")),
        WordPuzzleItem("сыр", "🧀", listOf("С", "Ы", "Р"), listOf("О", "М", "А")),
        WordPuzzleItem("мак", "🌺", listOf("М", "А", "К"), listOf("О", "С", "Т")),
        WordPuzzleItem("лук", "🧅", listOf("Л", "У", "К"), listOf("А", "С", "О")),
        WordPuzzleItem("нос", "👃", listOf("Н", "О", "С"), listOf("А", "К", "М")),
        WordPuzzleItem("ухо", "👂", listOf("У", "Х", "О"), listOf("А", "С", "К")),
        WordPuzzleItem("мяч", "⚽", listOf("М", "Я", "Ч"), listOf("А", "О", "С")),
        WordPuzzleItem("лев", "🦁", listOf("Л", "Е", "В"), listOf("А", "О", "С")),
        WordPuzzleItem("рак", "🦞", listOf("Р", "А", "К"), listOf("О", "С", "М")),
        WordPuzzleItem("зуб", "🦷", listOf("З", "У", "Б"), listOf("А", "О", "К")),
        WordPuzzleItem("кит", "🐳", listOf("К", "И", "Т"), listOf("А", "С", "О")),
        WordPuzzleItem("сон", "😴", listOf("С", "О", "Н"), listOf("А", "К", "Т")),
        WordPuzzleItem("лес", "🌳", listOf("Л", "Е", "С"), listOf("А", "О", "К"))
    )

    fun all(): List<WordPuzzleItem> = words

    fun random(): WordPuzzleItem = words.random()

    fun emojiFor(word: String): String =
        words.firstOrNull { it.word == word }?.emoji ?: "⭐"
}
