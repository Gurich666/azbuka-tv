package com.kids.azbuka.ui.components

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kids.azbuka.LocalAppContainer
import com.kids.azbuka.audio.Phrases
import com.kids.azbuka.data.RewardCatalog
import com.kids.azbuka.model.GameQuestion
import com.kids.azbuka.theme.LocalThemeConfig
import kotlinx.coroutines.launch

/**
 * Общий движок игр "выбери правильный вариант".
 * Без таймера, без проигрыша, без слова "ошибка".
 */
@Composable
fun ChoiceGame(
    title: String,
    titleEmoji: String,
    rounds: Int = 5,
    makeQuestion: (round: Int) -> GameQuestion,
    topContent: @Composable (GameQuestion) -> Unit,
    onExit: () -> Unit
) {
    val container = LocalAppContainer.current
    val config = LocalThemeConfig.current
    val settings by container.settingsRepository.settings.collectAsState()
    val scope = rememberCoroutineScope()

    var round by remember { mutableIntStateOf(0) }
    var question by remember { mutableStateOf(makeQuestion(0)) }
    var celebration by remember { mutableStateOf(false) }
    var done by remember { mutableStateOf(false) }
    var correctCount by remember { mutableIntStateOf(0) }

    fun speak(text: String) {
        if (settings.voiceEnabled) container.voicePlayer.speak(text)
    }

    LaunchedEffect(round) {
        question = makeQuestion(round)
        speak(question.prompt)
    }

    LaunchedEffect(done) {
        if (done) {
            container.progressRepository.incrementGamesCompleted()
            container.progressRepository.addSticker(RewardCatalog.random().id)
        }
    }

    fun onOption(option: String) {
        if (option == question.correctKey) {
            correctCount++
            if (settings.soundEnabled) container.soundEffects.success()
            celebration = true
            speak(Phrases.randomPraise())
        } else {
            if (settings.soundEnabled) container.soundEffects.soft()
            speak(Phrases.TRY_AGAIN)
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            BackButton { onExit() }
            ScreenTitle("$titleEmoji $title")
            Spacer(Modifier.weight(1f))
            Text(
                "Задание ${(round + 1).coerceAtMost(rounds)} из $rounds",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = config.onSurface
            )
        }

        topContent(question)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            question.options.forEach { option ->
                OptionCard(
                    label = option,
                    onClick = { onOption(option) },
                    modifier = Modifier
                        .weight(1f)
                        .height(170.dp)
                )
            }
        }
    }

    if (celebration) {
        Celebration(
            message = Phrases.randomPraise(),
            emoji = "⭐",
            onFinished = {
                celebration = false
                if (round + 1 >= rounds) {
                    done = true
                } else {
                    round++
                }
            }
        )
    }

    if (done) {
        GameDoneOverlay(
            correctCount = correctCount,
            rounds = rounds,
            onRetry = {
                round = 0
                correctCount = 0
                done = false
                question = makeQuestion(0)
            },
            onExit = onExit
        )
    }
}

/**
 * Экран завершения игры с доброй похвалой и таксой.
 */
@Composable
private fun GameDoneOverlay(
    correctCount: Int,
    rounds: Int,
    onRetry: () -> Unit,
    onExit: () -> Unit
) {
    val config = LocalThemeConfig.current
    Box(
        Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text("🌟", fontSize = 90.sp)
            Text("Молодец!", fontSize = 48.sp, fontWeight = FontWeight.ExtraBold, color = config.onSurface)
            Text(
                "Ты справился с $correctCount из $rounds заданий",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = config.onSurface
            )
            Spacer(Modifier.height(16.dp))
            DachshundProgress(
                progress = correctCount / rounds.toFloat(),
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .height(80.dp)
            )
            Spacer(Modifier.height(24.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                BigButton("🔄 Ещё раз", { onRetry() }, Modifier.size(width = 240.dp, height = 80.dp))
                BigButton("🏠 Готово", { onExit() }, Modifier.size(width = 220.dp, height = 80.dp))
            }
        }
    }
}
