package com.kids.azbuka.model

/**
 * Слово для игры "Собери слово по картинке".
 * @param word        слово строчными ("кот") для сравнения и озвучки
 * @param emoji       картинка/эмодзи ("🐱")
 * @param letters     правильные буквы по порядку (["К","О","Т"])
 * @param distractors лишние буквы-обманки (["А","М","С"])
 */
data class WordPuzzleItem(
    val word: String,
    val emoji: String,
    val letters: List<String>,
    val distractors: List<String>
) {
    /** Все буквы вперемешку (правильные + лишние). */
    val allLetters: List<String>
        get() = (letters + distractors).shuffled()
}
