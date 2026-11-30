package com.kids.azbuka.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.kids.azbuka.data.LettersRepository
import com.kids.azbuka.model.GameQuestion
import com.kids.azbuka.theme.LocalThemeConfig
import com.kids.azbuka.ui.components.ChoiceGame

/**
 * Игра «Найди букву».
 */
@Composable
fun FindLetterGameScreen(navController: NavHostController) {
    val config = LocalThemeConfig.current
    val letters = remember { LettersRepository().all() }

    ChoiceGame(
        title = "Найди букву",
        titleEmoji = "🔤",
        rounds = 5,
        makeQuestion = { _ ->
            val target = letters.random()
            val distractors = letters
                .filter { it.char != target.char }
                .shuffled()
                .take(2)
                .map { it.char }
            val options = (listOf(target.char) + distractors).shuffled()
            GameQuestion(
                prompt = "Найди букву ${target.char}",
                correctKey = target.char,
                options = options,
                answerLabel = "Буква ${target.char}"
            )
        },
        topContent = { _ ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("🔤", fontSize = 90.sp)
                Text("Найди букву", fontSize = 34.sp, color = config.onSurface)
            }
        },
        onExit = { navController.popBackStack() }
    )
}
