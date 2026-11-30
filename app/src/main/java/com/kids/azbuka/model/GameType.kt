package com.kids.azbuka.model

/**
 * Тип игры/раздела. LISTEN_REPEAT и FIND_PICTURE — "скоро" (опциональные).
 */
enum class GameType(val title: String, val emoji: String) {
    FIND_LETTER("Найди букву", "🔤"),
    FIND_NUMBER("Найди цифру", "🔢"),
    COUNT_ITEMS("Посчитай предметы", "🍎"),
    BUILD_WORD("Собери слово", "🧩"),
    LISTEN_REPEAT("Послушай и повтори", "🎧"),
    FIND_PICTURE("Найди картинку", "🖼️")
}
