package com.kids.azbuka.utils

/**
 * Русские числительные от 0 до 100 и склонение предметов.
 */
object NumberWords {

    enum class Gender { MASCULINE, FEMININE, NEUTER }

    private val ones = listOf(
        "", "один", "два", "три", "четыре", "пять",
        "шесть", "семь", "восемь", "девять"
    )
    private val teens = listOf(
        "десять", "одиннадцать", "двенадцать", "тринадцать", "четырнадцать",
        "пятнадцать", "шестнадцать", "семнадцать", "восемнадцать", "девятнадцать"
    )
    private val tens = listOf(
        "", "", "двадцать", "тридцать", "сорок", "пятьдесят",
        "шестьдесят", "семьдесят", "восемьдесят", "девяносто"
    )

    /**
     * Число словом. По умолчанию род мужской ("один", "два").
     * Для счёта предметов передавайте нужный род: "одно яблоко", "две рыбки".
     */
    fun number(n: Int, gender: Gender = Gender.MASCULINE): String {
        return when {
            n == 0 -> "ноль"
            n == 100 -> "сто"
            n < 0 || n > 100 -> n.toString()
            n == 1 -> when (gender) {
                Gender.MASCULINE -> "один"
                Gender.FEMININE -> "одна"
                Gender.NEUTER -> "одно"
            }
            n == 2 -> when (gender) {
                Gender.MASCULINE, Gender.NEUTER -> "два"
                Gender.FEMININE -> "две"
            }
            n < 10 -> ones[n]
            n < 20 -> teens[n - 10]
            else -> {
                val t = n / 10
                val o = n % 10
                if (o == 0) tens[t] else "${tens[t]} ${ones[o]}"
            }
        }
    }

    /**
     * Русская форма существительного по числу:
     * 1 яблоко, 2 яблока, 5 яблок.
     */
    fun plural(n: Int, one: String, two: String, many: String): String {
        val m = n % 100
        val r = n % 10
        return when {
            r == 1 && m != 11 -> one
            r in 2..4 && (m < 12 || m > 14) -> two
            else -> many
        }
    }

    fun applePlural(n: Int): String = plural(n, "яблоко", "яблока", "яблок")
}
