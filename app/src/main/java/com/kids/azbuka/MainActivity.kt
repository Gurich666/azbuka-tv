package com.kids.azbuka

import android.os.Bundle
import android.view.KeyEvent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.CompositionLocalProvider
import com.kids.azbuka.input.InputCommand
import com.kids.azbuka.input.RemoteCommand
import com.kids.azbuka.navigation.AppNavigation
import com.kids.azbuka.theme.AppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val container = (application as KidsTvApp).container
        setContent {
            CompositionLocalProvider(LocalAppContainer provides container) {
                AppTheme {
                    AppNavigation()
                }
            }
        }
    }

    /**
     * Перенаправляет кнопки геймпада (A -> OK, B -> Back) и
     * пропускает все клавиши через абстракцию ввода.
     */
    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        val container = (application as? KidsTvApp)?.container
        val remapped = remapGamepad(event)

        container?.inputController?.let { controller ->
            val command = controller.mapKeyEvent(remapped.keyCode)
            if (command != InputCommand.NONE) {
                controller.emit(RemoteCommand(command, controller.sourceOf(remapped.keyCode)))
            }
        }

        return super.dispatchKeyEvent(remapped)
    }

    private fun remapGamepad(event: KeyEvent): KeyEvent {
        val target = when (event.keyCode) {
            KeyEvent.KEYCODE_BUTTON_A -> KeyEvent.KEYCODE_DPAD_CENTER
            KeyEvent.KEYCODE_BUTTON_B -> KeyEvent.KEYCODE_BACK
            else -> return event
        }
        return KeyEvent(
            event.downTime,
            event.eventTime,
            event.action,
            target,
            event.repeatCount,
            event.metaState
        )
    }
}
