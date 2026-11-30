package com.kids.azbuka.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.kids.azbuka.LocalAppContainer
import com.kids.azbuka.audio.Phrases
import com.kids.azbuka.model.ProgressState
import com.kids.azbuka.navigation.Routes
import com.kids.azbuka.theme.LocalThemeConfig
import com.kids.azbuka.ui.components.DachshundProgress
import com.kids.azbuka.ui.components.MenuCard

/**
 * Главный экран: крупные карточки разделов и быстрые игры.
 */
@Composable
fun HomeScreen(navController: NavHostController) {
    val container = LocalAppContainer.current
    val config = LocalThemeConfig.current
    val settings by container.settingsRepository.settings.collectAsState()
    val progress by container.progressRepository.progress.collectAsState(initial = ProgressState())

    LaunchedEffect(Unit) {
        if (settings.voiceEnabled) container.voicePlayer.speak(Phrases.CHOOSE_GAME)
    }

    val rangeCount = (settings.rangeMax - settings.rangeMin + 1).coerceAtLeast(1)
    val overall = (
        progress.learnedLetters.size / 33f +
            progress.learnedNumbers.size / rangeCount.toFloat()
        ) / 2f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(28.dp),
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Text(
            text = "Азбука и Цифры",
            fontSize = 46.sp,
            fontWeight = FontWeight.ExtraBold,
            color = config.onSurface
        )
        DachshundProgress(
            progress = overall,
            modifier = Modifier
                .fillMaxWidth()
                .height(92.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            MenuCard("🔤", "Учить буквы", { navController.navigate(Routes.LETTERS) }, Modifier.weight(1f).height(150.dp))
            MenuCard("🔢", "Учить цифры", { navController.navigate(Routes.NUMBERS) }, Modifier.weight(1f).height(150.dp))
            MenuCard("🎮", "Игры", { navController.navigate(Routes.GAMES) }, Modifier.weight(1f).height(150.dp))
            MenuCard("🏆", "Награды", { navController.navigate(Routes.REWARDS) }, Modifier.weight(1f).height(150.dp))
            MenuCard("👨‍👩‍👧", "Родителям", { navController.navigate(Routes.PARENT_GATE) }, Modifier.weight(1f).height(150.dp))
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            MenuCard("🔎", "Найди букву", { navController.navigate(Routes.FIND_LETTER) }, Modifier.weight(1f).height(150.dp))
            MenuCard("🔎", "Найди цифру", { navController.navigate(Routes.FIND_NUMBER) }, Modifier.weight(1f).height(150.dp))
            MenuCard("🍎", "Посчитай", { navController.navigate(Routes.COUNT) }, Modifier.weight(1f).height(150.dp))
            MenuCard("🧩", "Собери слово", { navController.navigate(Routes.BUILD_WORD) }, Modifier.weight(1f).height(150.dp))
        }
    }
}
