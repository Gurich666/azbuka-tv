package com.kids.azbuka.data

import com.kids.azbuka.model.NumberItem
import com.kids.azbuka.utils.NumberWords

/**
 * Источник данных: числа от 1 до 100.
 */
class NumbersRepository {

    fun number(value: Int): NumberItem {
        val v = value.coerceIn(1, 100)
        return NumberItem(
            value = v,
            word = NumberWords.number(v),
            emoji = "🍎",
            itemsPhrase = "${NumberWords.number(v, NumberWords.Gender.NEUTER)} ${NumberWords.applePlural(v)}"
        )
    }

    fun numbers(range: IntRange): List<NumberItem> {
        val from = range.first.coerceIn(1, 100)
        val to = range.last.coerceIn(from, 100)
        return (from..to).map { number(it) }
    }
}
