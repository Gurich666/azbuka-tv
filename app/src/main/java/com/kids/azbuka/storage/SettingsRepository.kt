package com.kids.azbuka.storage

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.kids.azbuka.model.AppSettings
import com.kids.azbuka.model.ThemeMode
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

private val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

/**
 * Хранит настройки через DataStore Preferences.
 * `settings` — StateFlow, чтобы экраны могли использовать collectAsState() без начального значения.
 */
class SettingsRepository(private val context: Context) {

    private object Keys {
        val VOICE = booleanPreferencesKey("voice_enabled")
        val SOUND = booleanPreferencesKey("sound_enabled")
        val RANGE_MIN = intPreferencesKey("range_min")
        val RANGE_MAX = intPreferencesKey("range_max")
        val THEME = stringPreferencesKey("theme_mode")
        val TIME_LIMIT = intPreferencesKey("time_limit_minutes")
    }

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    val settings: StateFlow<AppSettings> = context.settingsDataStore.data
        .map { p ->
            AppSettings(
                voiceEnabled = p[Keys.VOICE] ?: true,
                soundEnabled = p[Keys.SOUND] ?: true,
                rangeMin = p[Keys.RANGE_MIN] ?: 1,
                rangeMax = p[Keys.RANGE_MAX] ?: 10,
                themeMode = runCatching { ThemeMode.valueOf(p[Keys.THEME] ?: "") }
                    .getOrDefault(ThemeMode.AUTO),
                timeLimitMinutes = p[Keys.TIME_LIMIT] ?: 0
            )
        }
        .catch { emit(AppSettings()) }
        .stateIn(scope, SharingStarted.Eagerly, AppSettings())

    suspend fun setVoice(enabled: Boolean) {
        context.settingsDataStore.edit { it[Keys.VOICE] = enabled }
    }

    suspend fun setSound(enabled: Boolean) {
        context.settingsDataStore.edit { it[Keys.SOUND] = enabled }
    }

    suspend fun setRange(min: Int, max: Int) {
        val m = min.coerceIn(1, 100)
        context.settingsDataStore.edit {
            it[Keys.RANGE_MIN] = m
            it[Keys.RANGE_MAX] = max.coerceIn(m, 100)
        }
    }

    suspend fun setTheme(mode: ThemeMode) {
        context.settingsDataStore.edit { it[Keys.THEME] = mode.name }
    }

    suspend fun setTimeLimit(minutes: Int) {
        context.settingsDataStore.edit { it[Keys.TIME_LIMIT] = minutes.coerceIn(0, 300) }
    }
}
