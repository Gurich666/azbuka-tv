package com.kids.azbuka.input

import android.view.KeyEvent
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow

/**
 * Реализация ввода, сопоставляющая кнопки пульта и геймпада с командами.
 * Навигацию по фокусу выполняет сам Compose (D-pad), а здесь мы
 * лишь фиксируем команды для глобальных действий (MENU и т.п.)
 * и оставляем точку подключения для телефона-пульта.
 */
class DpadInputController : AppInputController {

    private val _commands = MutableSharedFlow<RemoteCommand>(extraBufferCapacity = 32)
    override val commands: SharedFlow<RemoteCommand> = _commands

    override fun mapKeyEvent(keyCode: Int): InputCommand = when (keyCode) {
        KeyEvent.KEYCODE_DPAD_UP -> InputCommand.UP
        KeyEvent.KEYCODE_DPAD_DOWN -> InputCommand.DOWN
        KeyEvent.KEYCODE_DPAD_LEFT -> InputCommand.LEFT
        KeyEvent.KEYCODE_DPAD_RIGHT -> InputCommand.RIGHT
        KeyEvent.KEYCODE_DPAD_CENTER,
        KeyEvent.KEYCODE_ENTER,
        KeyEvent.KEYCODE_NUMPAD_ENTER,
        KeyEvent.KEYCODE_BUTTON_A,
        KeyEvent.KEYCODE_BUTTON_X,
        KeyEvent.KEYCODE_BUTTON_START -> InputCommand.OK
        KeyEvent.KEYCODE_BACK,
        KeyEvent.KEYCODE_BUTTON_B,
        KeyEvent.KEYCODE_ESCAPE -> InputCommand.BACK
        KeyEvent.KEYCODE_MENU,
        KeyEvent.KEYCODE_BUTTON_Y,
        KeyEvent.KEYCODE_BUTTON_SELECT,
        KeyEvent.KEYCODE_SETTINGS -> InputCommand.MENU
        else -> InputCommand.NONE
    }

    override fun sourceOf(keyCode: Int): InputSource = when (keyCode) {
        KeyEvent.KEYCODE_BUTTON_A,
        KeyEvent.KEYCODE_BUTTON_B,
        KeyEvent.KEYCODE_BUTTON_X,
        KeyEvent.KEYCODE_BUTTON_Y,
        KeyEvent.KEYCODE_BUTTON_START,
        KeyEvent.KEYCODE_BUTTON_SELECT -> InputSource.GAMEPAD
        else -> InputSource.REMOTE
    }

    override fun emit(command: RemoteCommand) {
        _commands.tryEmit(command)
    }
}
