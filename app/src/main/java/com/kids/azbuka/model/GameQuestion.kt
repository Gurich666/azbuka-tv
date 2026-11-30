package com.kids.azbuka.model

/**
 * Одно задание в игре "выбери правильный вариант".
 * @param prompt      текст задания для озвучки ("Найди букву А")
 * @param correctKey  правильный ответ ("А" или "5")
 * @param options     все варианты (3–4 штуки)
 * @param emoji       дополнительный эмодзи (для игры "Посчитай предметы")
 * @param answerLabel текст похвалы с ответом ("Буква А", "Цифра 5")
 */
data class GameQuestion(
    val prompt: String,
    val correctKey: String,
    val options: List<String>,
    val emoji: String = "",
    val answerLabel: String = ""
)
