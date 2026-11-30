package com.kids.azbuka.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

/**
 * Реализация озвучки через Android TextToSpeech (русский, по возможности женский голос).
 * Если TTS недоступен — приложение не падает, а ready = false.
 */
class TtsVoicePlayer(context: Context) : VoicePlayer {

    private val _ready = MutableStateFlow(false)
    override val ready: StateFlow<Boolean> = _ready.asStateFlow()

    private var tts: TextToSpeech? = null

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val result = tts?.setLanguage(Locale("ru", "RU"))
                    ?: TextToSpeech.LANG_NOT_SUPPORTED
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    _ready.value = false
                } else {
                    pickFemaleVoice()
                    _ready.value = true
                }
            }
        }
    }

    private fun pickFemaleVoice() {
        runCatching {
            val voices = tts?.voices ?: return
            val female = voices.firstOrNull {
                it.locale.language == "ru" &&
                    (it.name.lowercase().contains("female") ||
                        it.name.lowercase().contains("жен"))
            }
            if (female != null) {
                tts?.voice = female
            }
        }
    }

    override fun speak(text: String) {
        if (!_ready.value || text.isBlank()) return
        runCatching {
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "azbuka_${System.currentTimeMillis()}")
        }
    }

    override fun stop() {
        runCatching { tts?.stop() }
    }

    override fun shutdown() {
        runCatching {
            tts?.stop()
            tts?.shutdown()
        }
        tts = null
    }
}
