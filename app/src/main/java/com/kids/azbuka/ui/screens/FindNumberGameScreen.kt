package com.kids.azbuka.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.kids.azbuka.LocalAppContainer
import com.kids.azbuka.model.GameQuestion
import com.kids.azbuka.theme.LocalThemeConfig
import com.kids.azbuka.ui.components.ChoiceGame

/**
 * Игра «Найди цифру». Диапазон зависит от выбранного диапазона обучения.
 */
@Composable
fun FindNumberGameScreen(navController: NavHostController) {
    val container = LocalAppContainer.current
    val config = LocalThemeConfig.current
    val settings by container.settingsRepository.settings.collectAsState()

    ChoiceGame(
        title = "Найди цифру",
        titleEmoji = "🔢",
        rounds = 5,
        makeQuestion = { _ ->
            val min = settings.rangeMin.coerceIn(1, 100)
            val max = settings.rangeMax.coerceIn(min, 100)
            val target = (min..max).random()
            val pool = (min..max).filter { it != target }.shuffled()
            val distractors = pool.take(2).map { it.toString() }
            val options = (listOf(target.toString()) + distractors).shuffled()
            GameQuestion(
                prompt = "Найди цифру $target",
                correctKey = target.toString(),
                options = options,
                answerLabel = "Цифра $target"
            )
        },
        topContent = { _ ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("🔢", fontSize = 90.sp)
                Text("Найди цифру", fontSize = 34.sp, color = config.onSurface)
            }
        },
        onExit = { navController.popBackStack() }
    )
}
