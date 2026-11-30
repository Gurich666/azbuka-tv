package com.kids.azbuka.input

/**
 * Источник команды ввода.
 */
enum class InputSource { REMOTE, GAMEPAD, PHONE, KEYBOARD }

/**
 * Команда с указанием источника. Готово к приёму команд
 * от будущего приложения-пульта на телефоне.
 */
data class RemoteCommand(
    val command: InputCommand,
    val source: InputSource
)
