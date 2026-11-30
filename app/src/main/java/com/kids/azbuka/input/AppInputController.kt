package com.kids.azbuka.input

import kotlinx.coroutines.flow.SharedFlow

/**
 * Абстракция ввода для пульта, геймпада и телефона-пульта.
 */
interface AppInputController {
    /** Поток команд (используется для MENU и будущего приложения-пульта). */
    val commands: SharedFlow<RemoteCommand>

    /** Сопоставить код клавиши Android с командой. */
    fun mapKeyEvent(keyCode: Int): InputCommand

    /** Определить источник по коду клавиши. */
    fun sourceOf(keyCode: Int): InputSource

    /** Принять внешнюю команду (например, от телефона-пульта). */
    fun emit(command: RemoteCommand)
}
