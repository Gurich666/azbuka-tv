package com.kids.azbuka.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.kids.azbuka.LocalAppContainer
import com.kids.azbuka.data.CountItem
import com.kids.azbuka.model.GameQuestion
import com.kids.azbuka.theme.LocalThemeConfig
import com.kids.azbuka.ui.components.ChoiceGame

/**
 * Игра «Посчитай предметы».
 */
@Composable
fun CountItemsGameScreen(navController: NavHostController) {
    val container = LocalAppContainer.current
    val config = LocalThemeConfig.current
    val settings by container.settingsRepository.settings.collectAsState()

    ChoiceGame(
        title = "Посчитай предметы",
        titleEmoji = "🍎",
        rounds = 5,
        makeQuestion = { _ ->
            // Счёт до 10 — безопасно и понятно для 4 лет
            val max = minOf(settings.rangeMax.coerceAtLeast(1), 10)
            val count = (1..max).random()
            val item: CountItem = CountItem.ALL.random()
            val pool = (1..10).filter { it != count }.shuffled()
            val distractors = pool.take(2).map { it.toString() }
            val options = (listOf(count.toString()) + distractors).shuffled()
            GameQuestion(
                prompt = "Сколько предметов?",
                correctKey = count.toString(),
                options = options,
                emoji = item.emoji,
                answerLabel = item.labelFor(count)
            )
        },
        topContent = { q ->
            val count = q.correctKey.toIntOrNull() ?: 0
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Сколько предметов?", fontSize = 32.sp, color = config.onSurface)
                Spacer(Modifier.size(10.dp))
                val shown = minOf(count, 20)
                val rows = (shown + 4) / 5
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    for (r in 0 until rows) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            for (c in 0 until 5) {
                                val idx = r * 5 + c
                                if (idx < shown) {
                                    Text(q.emoji, fontSize = 42.sp)
                                } else {
                                    Spacer(Modifier.size(42.dp))
                                }
                            }
                        }
                    }
                }
            }
        },
        onExit = { navController.popBackStack() }
    )
}
