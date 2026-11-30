package com.kids.azbuka.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.kids.azbuka.LocalAppContainer
import com.kids.azbuka.audio.Phrases
import com.kids.azbuka.data.WordPuzzleRepository
import com.kids.azbuka.theme.LocalThemeConfig
import com.kids.azbuka.ui.components.BackButton
import com.kids.azbuka.ui.components.BigButton
import com.kids.azbuka.ui.components.Celebration
import com.kids.azbuka.ui.components.DachshundProgress
import com.kids.azbuka.ui.components.FocusableCard
import com.kids.azbuka.ui.components.ScreenTitle
import kotlinx.coroutines.launch

/**
 * Игра «Собери слово по картинке».
 * Без drag-and-drop: выбор буквы — фокус + кнопка OK.
 */
@Composable
fun BuildWordGameScreen(navController: NavHostController) {
    val container = LocalAppContainer.current
    val config = LocalThemeConfig.current
    val settings by container.settingsRepository.settings.collectAsState()
    val scope = rememberCoroutineScope()

    val puzzles = remember { WordPuzzleRepository().all() }
    var puzzleIndex by remember { mutableIntStateOf(0) }
    val puzzle = puzzles[puzzleIndex]

    var pool by remember { mutableStateOf(puzzles[0].allLetters) }
    var chosen by remember { mutableStateOf<List<Int>>(emptyList()) }
    var used by remember { mutableStateOf(List(puzzles[0].allLetters.size) { false }) }
    var celebration by remember { mutableStateOf(false) }
    var done by remember { mutableStateOf(false) }
    var completedCount by remember { mutableIntStateOf(0) }

    fun speak(text: String) {
        if (settings.voiceEnabled) container.voicePlayer.speak(text)
    }

    LaunchedEffect(puzzleIndex) {
        val p = puzzles[puzzleIndex]
        pool = p.allLetters
        chosen = emptyList()
        used = List(pool.size) { false }
        speak(Phrases.BUILD_WORD)
    }

    fun choose(i: Int) {
        if (used[i] || chosen.size >= puzzle.letters.size) return
        val nextChosen = chosen + i
        chosen = nextChosen
        used = used.toMutableList().also { it[i] = true }
        if (settings.soundEnabled) container.soundEffects.soft()
        speak(pool[i])
        if (nextChosen.size == puzzle.letters.size) {
            checkWord(nextChosen)
        }
    }

    fun checkWord(selected: List<Int>) {
        val built = selected.joinToString("") { pool[it] }
        if (built == puzzle.word.uppercase()) {
            if (settings.soundEnabled) container.soundEffects.success()
            celebration = true
            speak(Phrases.randomPraise())
            scope.launch {
                container.progressRepository.addStars(1)
                container.progressRepository.addSticker(puzzle.word)
                container.progressRepository.markWordBuilt(puzzle.word)
            }
        } else {
            speak(Phrases.TRY_AGAIN)
            chosen = emptyList()
            used = List(pool.size) { false }
        }
    }

    fun undo() {
        if (chosen.isEmpty()) return
        val last = chosen.last()
        chosen = chosen.dropLast(1)
        used = used.toMutableList().also { it[last] = false }
        if (settings.soundEnabled) container.soundEffects.soft()
    }

    fun clear() {
        chosen = emptyList()
        used = List(pool.size) { false }
        if (settings.soundEnabled) container.soundEffects.soft()
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            BackButton { navController.popBackStack() }
            ScreenTitle("🧩 Собери слово")
            Spacer(Modifier.weight(1f))
            Text(
                "Слово ${(puzzleIndex + 1).coerceAtMost(3)} из 3",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = config.onSurface
            )
        }

        // Картинка и ячейки слова
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(puzzle.emoji, fontSize = 110.sp)
            Spacer(Modifier.size(40.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                for (j in puzzle.letters.indices) {
                    val letter = if (j < chosen.size) pool[chosen[j]] else ""
                    Box(
                        Modifier
                            .size(90.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(config.surface)
                            .border(3.dp, config.focus, RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            letter,
                            fontSize = 44.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = config.onSurface
                        )
                    }
                }
            }
        }

        // Кнопки управления
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BigButton("↩ Убрать последнюю", { undo() }, Modifier.size(width = 300.dp, height = 70.dp))
            Spacer(Modifier.size(20.dp))
            BigButton("🗑 Очистить", { clear() }, Modifier.size(width = 220.dp, height = 70.dp))
        }

        // Буквы внизу
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            pool.forEachIndexed { i, letter ->
                LetterTile(
                    letter = letter,
                    used = used[i],
                    onClick = { choose(i) },
                    modifier = Modifier
                        .weight(1f)
                        .height(120.dp)
                )
            }
        }
    }

    if (celebration) {
        Celebration(
            message = Phrases.randomPraise(),
            emoji = puzzle.emoji,
            onFinished = {
                celebration = false
                completedCount++
                if (completedCount >= 3) {
                    done = true
                } else {
                    puzzleIndex++
                }
            }
        )
    }

    if (done) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("🎉", fontSize = 90.sp)
                Text("Отлично!", fontSize = 46.sp, fontWeight = FontWeight.ExtraBold, color = config.onSurface)
                Text("Ты собрал три слова!", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = config.onSurface)
                Spacer(Modifier.height(16.dp))
                DachshundProgress(
                    progress = 1f,
                    modifier = Modifier
                        .fillMaxWidth(0.6f)
                        .height(80.dp)
                )
                Spacer(Modifier.height(24.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                    BigButton("🔄 Ещё раз", {
                        completedCount = 0
                        puzzleIndex = 0
                        done = false
                    }, Modifier.size(width = 240.dp, height = 80.dp))
                    BigButton("🏠 Готово", { navController.popBackStack() }, Modifier.size(width = 220.dp, height = 80.dp))
                }
            }
        }
    }
}

@Composable
private fun LetterTile(
    letter: String,
    used: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val config = LocalThemeConfig.current
    if (used) {
        Box(
            modifier
                .clip(RoundedCornerShape(24.dp))
                .background(config.surface.copy(alpha = 0.4f)),
            contentAlignment = Alignment.Center
        ) {
            Text(letter, fontSize = 48.sp, fontWeight = FontWeight.ExtraBold, color = config.onSurface.copy(alpha = 0.2f))
        }
    } else {
        FocusableCard(
            onClick = onClick,
            modifier = modifier,
            containerColor = config.surface,
            focusColor = config.focus
        ) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(letter, fontSize = 48.sp, fontWeight = FontWeight.ExtraBold, color = config.onSurface)
            }
        }
    }
}
