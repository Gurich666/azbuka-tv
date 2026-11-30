package com.kids.azbuka.audio

import kotlinx.coroutines.flow.StateFlow

/**
 * Абстракция озвучки. Позволяет легко заменить TTS на
 * заранее записанные женские голосовые файлы.
 */
interface VoicePlayer {
    /** true, если озвучка готова (русский язык доступен). */
    val ready: StateFlow<Boolean>

    /** Произнести фразу женским голосом. */
    fun speak(text: String)

    /** Остановить текущую речь. */
    fun stop()

    /** Освободить ресурсы. */
    fun shutdown()
}
