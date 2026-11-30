package com.kids.azbuka.audio

/**
 * Все фразы для женской озвучки.
 * Используются как константы; этот же список — "техзадание" для записи аудиофайлов.
 */
object Phrases {

    const val CHOOSE_GAME = "Выбери игру"
    const val CHOOSE_LETTER = "Выбери букву"
    const val CHOOSE_NUMBER = "Выбери цифру"
    const val CHOOSE_RANGE = "Выбери диапазон цифр"
    const val CHOOSE_GAME_SECTION = "Выбери игру"
    const val FIND_LETTER = "Найди букву"
    const val FIND_NUMBER = "Найди цифру"
    const val COUNT_ITEMS = "Сколько предметов?"
    const val BUILD_WORD = "Собери слово"
    const val REPEAT_SOUND = "Повторить звук"
    const val REPEAT = "Повторить"
    const val BACK = "Назад"
    const val WELL_DONE = "Молодец!"
    const val EXCELLENT = "Отлично!"
    const val GREAT = "Здорово!"
    const val SMART = "Умница!"
    const val GOOD_JOB = "Ты молодец!"
    const val TRY_AGAIN = "Попробуй ещё раз"
    const val TIME_TO_REST = "Пора отдохнуть"
    const val REST_MESSAGE = "Мы хорошо позанимались!"
    const val PARENT_ZONE = "Родительская зона"
    const val HOLD_OK = "Удерживайте кнопку ОК три секунды"
    const val SOON = "Это будет скоро"
    const val REWARD = "Твои награды"

    private val praises = listOf(WELL_DONE, EXCELLENT, GREAT, SMART, GOOD_JOB)

    /** Случайная добрая похвала. */
    fun randomPraise(): String = praises.random()
}
