package com.kids.azbuka

import android.content.Context
import androidx.compose.runtime.staticCompositionLocalOf
import com.kids.azbuka.audio.SoundEffects
import com.kids.azbuka.audio.TtsVoicePlayer
import com.kids.azbuka.audio.VoicePlayer
import com.kids.azbuka.input.AppInputController
import com.kids.azbuka.input.DpadInputController
import com.kids.azbuka.storage.ProgressRepository
import com.kids.azbuka.storage.SettingsRepository

/**
 * Простой контейнер зависимостей (без DI-фреймворков).
 */
class AppContainer(context: Context) {
    private val appContext = context.applicationContext

    val settingsRepository = SettingsRepository(appContext)
    val progressRepository = ProgressRepository(appContext)
    val voicePlayer: VoicePlayer = TtsVoicePlayer(appContext)
    val soundEffects = SoundEffects()
    val inputController: AppInputController = DpadInputController()
}

/**
 * CompositionLocal, через который экраны получают доступ к репозиториям.
 */
val LocalAppContainer = staticCompositionLocalOf<AppContainer> {
    error("AppContainer не предоставлен")
}
