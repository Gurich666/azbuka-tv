package com.kids.azbuka.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.kids.azbuka.LocalAppContainer
import com.kids.azbuka.audio.Phrases
import com.kids.azbuka.data.LettersRepository
import com.kids.azbuka.model.Letter
import com.kids.azbuka.model.ProgressState
import com.kids.azbuka.navigation.Routes
import com.kids.azbuka.theme.LocalThemeConfig
import com.kids.azbuka.ui.components.BackButton
import com.kids.azbuka.ui.components.DachshundProgress
import com.kids.azbuka.ui.components.FocusableCard
import com.kids.azbuka.ui.components.ScreenTitle

/**
 * Экран изучения букв: сетка крупных карточек.
 */
@Composable
fun LettersScreen(navController: NavHostController) {
    val container = LocalAppContainer.current
    val config = LocalThemeConfig.current
    val settings by container.settingsRepository.settings.collectAsState()
    val progress by container.progressRepository.progress.collectAsState(initial = ProgressState())
    val letters = remember { LettersRepository().all() }

    LaunchedEffect(Unit) {
        if (settings.voiceEnabled) container.voicePlayer.speak(Phrases.CHOOSE_LETTER)
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            BackButton { navController.popBackStack() }
            ScreenTitle("Учим буквы")
        }
        DachshundProgress(
            progress = progress.learnedLetters.size / 33f,
            modifier = Modifier
                .fillMaxWidth()
                .height(78.dp)
        )
        LazyVerticalGrid(
            columns = GridCells.Fixed(6),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(letters) { letter ->
                LetterCard(letter) { navController.navigate(Routes.letter(letter.index)) }
            }
        }
    }
}

@Composable
private fun LetterCard(letter: Letter, onClick: () -> Unit) {
    val config = LocalThemeConfig.current
    FocusableCard(onClick = onClick, containerColor = config.surface, focusColor = config.focus) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = letter.char,
                fontSize = 42.sp,
                fontWeight = FontWeight.ExtraBold,
                color = config.onSurface
            )
            Text(text = letter.emoji, fontSize = 26.sp)
        }
    }
}
