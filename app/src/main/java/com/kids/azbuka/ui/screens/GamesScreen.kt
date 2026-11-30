package com.kids.azbuka.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.kids.azbuka.LocalAppContainer
import com.kids.azbuka.audio.Phrases
import com.kids.azbuka.navigation.Routes
import com.kids.azbuka.ui.components.BackButton
import com.kids.azbuka.ui.components.MenuCard
import com.kids.azbuka.ui.components.ScreenTitle

/**
 * Экран выбора игр.
 */
@Composable
fun GamesScreen(navController: NavHostController) {
    val container = LocalAppContainer.current
    val settings by container.settingsRepository.settings.collectAsState()

    LaunchedEffect(Unit) {
        if (settings.voiceEnabled) container.voicePlayer.speak(Phrases.CHOOSE_GAME_SECTION)
    }

    fun speakSoon() {
        if (settings.voiceEnabled) container.voicePlayer.speak(Phrases.SOON)
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(28.dp),
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            BackButton { navController.popBackStack() }
            ScreenTitle("Игры")
        }

        Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
            MenuCard("🔤", "Найди букву", { navController.navigate(Routes.FIND_LETTER) }, Modifier.weight(1f).height(150.dp))
            MenuCard("🔢", "Найди цифру", { navController.navigate(Routes.FIND_NUMBER) }, Modifier.weight(1f).height(150.dp))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
            MenuCard("🍎", "Посчитай предметы", { navController.navigate(Routes.COUNT) }, Modifier.weight(1f).height(150.dp))
            MenuCard("🧩", "Собери слово", { navController.navigate(Routes.BUILD_WORD) }, Modifier.weight(1f).height(150.dp))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
            MenuCard("🎧", "Послушай и повтори", { speakSoon() }, Modifier.weight(1f).height(130.dp), titleSize = 16)
            MenuCard("🖼️", "Найди картинку", { speakSoon() }, Modifier.weight(1f).height(130.dp), titleSize = 16)
        }
    }
}
