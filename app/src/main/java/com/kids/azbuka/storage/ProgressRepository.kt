package com.kids.azbuka.storage

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.kids.azbuka.model.ProgressState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

private val Context.progressDataStore: DataStore<Preferences> by preferencesDataStore(name = "progress")

/**
 * Хранит обезличенный прогресс ребёнка через DataStore Preferences.
 */
class ProgressRepository(private val context: Context) {

    private object Keys {
        val LETTERS = stringSetPreferencesKey("learned_letters")
        val NUMBERS = stringSetPreferencesKey("learned_numbers")
        val STARS = intPreferencesKey("stars")
        val STICKERS = stringSetPreferencesKey("stickers")
        val GAMES = intPreferencesKey("games_completed")
        val WORDS = stringSetPreferencesKey("words_built")
        val SECONDS = longPreferencesKey("total_seconds")
    }

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    val progress: StateFlow<ProgressState> = context.progressDataStore.data
        .map { p ->
            ProgressState(
                learnedLetters = (p[Keys.LETTERS] ?: emptySet()).mapNotNull { it.toIntOrNull() }.toSet(),
                learnedNumbers = (p[Keys.NUMBERS] ?: emptySet()).mapNotNull { it.toIntOrNull() }.toSet(),
                stars = p[Keys.STARS] ?: 0,
                stickers = p[Keys.STICKERS] ?: emptySet(),
                gamesCompleted = p[Keys.GAMES] ?: 0,
                wordsBuilt = p[Keys.WORDS] ?: emptySet(),
                totalSessionSeconds = p[Keys.SECONDS] ?: 0L
            )
        }
        .catch { emit(ProgressState()) }
        .stateIn(scope, SharingStarted.Eagerly, ProgressState())

    suspend fun markLetterLearned(index: Int) = update { it.copy(learnedLetters = it.learnedLetters + index) }

    suspend fun markNumberLearned(value: Int) = update { it.copy(learnedNumbers = it.learnedNumbers + value) }

    suspend fun addStars(n: Int) = update { it.copy(stars = it.stars + n) }

    suspend fun addSticker(id: String) = update { it.copy(stickers = it.stickers + id) }

    suspend fun markWordBuilt(word: String) = update { it.copy(wordsBuilt = it.wordsBuilt + word) }

    suspend fun incrementGamesCompleted() = update { it.copy(gamesCompleted = it.gamesCompleted + 1) }

    suspend fun addSessionSecond() = update { it.copy(totalSessionSeconds = it.totalSessionSeconds + 1) }

    suspend fun reset() {
        context.progressDataStore.edit { it.clear() }
    }

    private suspend fun update(transform: (ProgressState) -> ProgressState) {
        val current = progress.first()
        val next = transform(current)
        context.progressDataStore.edit { p ->
            p[Keys.LETTERS] = next.learnedLetters.map { it.toString() }.toSet()
            p[Keys.NUMBERS] = next.learnedNumbers.map { it.toString() }.toSet()
            p[Keys.STARS] = next.stars
            p[Keys.STICKERS] = next.stickers
            p[Keys.GAMES] = next.gamesCompleted
            p[Keys.WORDS] = next.wordsBuilt
            p[Keys.SECONDS] = next.totalSessionSeconds
        }
    }
}
