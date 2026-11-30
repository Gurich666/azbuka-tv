package com.kids.azbuka.data

/**
 * Предметы для игры "Посчитай предметы".
 * one/two/many — формы слова: 1 мячик, 2 мячика, 5 мячиков.
 */
data class CountItem(
    val name: String,
    val emoji: String,
    val one: String,
    val two: String,
    val many: String,
    val gender: com.kids.azbuka.utils.NumberWords.Gender
) {
    fun labelFor(n: Int): String {
        val count = com.kids.azbuka.utils.NumberWords.number(n, gender)
        val noun = com.kids.azbuka.utils.NumberWords.plural(n, one, two, many)
        return "$count $noun"
    }

    companion object {
        val ALL = listOf(
            CountItem("яблоко", "🍎", "яблоко", "яблока", "яблок", com.kids.azbuka.utils.NumberWords.Gender.NEUTER),
            CountItem("мячик", "⚽", "мячик", "мячика", "мячиков", com.kids.azbuka.utils.NumberWords.Gender.MASCULINE),
            CountItem("звездочка", "⭐", "звездочка", "звездочки", "звездочек", com.kids.azbuka.utils.NumberWords.Gender.FEMININE),
            CountItem("рыбка", "🐟", "рыбка", "рыбки", "рыбок", com.kids.azbuka.utils.NumberWords.Gender.FEMININE),
            CountItem("цветочек", "🌸", "цветочек", "цветочка", "цветочков", com.kids.azbuka.utils.NumberWords.Gender.MASCULINE)
        )
    }
}
