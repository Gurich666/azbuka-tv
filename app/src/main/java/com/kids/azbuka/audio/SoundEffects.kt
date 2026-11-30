package com.kids.azbuka.audio

import android.media.AudioManager
import android.media.ToneGenerator

/**
 * Простые мягкие звуковые эффекты через ToneGenerator.
 * Громкость снижена, чтобы не пугать ребёнка.
 * В будущем можно заменить на записанные аудиофайлы.
 */
class SoundEffects {

    private var tone: ToneGenerator? = ToneGenerator(AudioManager.STREAM_MUSIC, 40)

    /** Мягкий "приятный" звук для правильного ответа. */
    fun success() {
        runCatching { tone?.startTone(ToneGenerator.TONE_PROP_ACK, 140) }
    }

    /** Очень мягкий нейтральный звук для подсказки. */
    fun soft() {
        runCatching { tone?.startTone(ToneGenerator.TONE_PROP_BEEP, 90) }
    }

    fun release() {
        runCatching { tone?.release() }
        tone = null
    }
}
