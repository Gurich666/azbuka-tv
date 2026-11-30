package com.kids.azbuka.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.kids.azbuka.LocalAppContainer
import com.kids.azbuka.data.LettersRepository
import com.kids.azbuka.theme.LocalThemeConfig
import com.kids.azbuka.ui.components.BackButton
import com.kids.azbuka.ui.components.BigButton
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Экран одной буквы: крупная буква, картинка, слово, озвучка.
 */
@Composable
fun LetterDetailScreen(navController: NavHostController, index: Int) {
    val container = LocalAppContainer.current
    val config = LocalThemeConfig.current
    val settings by container.settingsRepository.settings.collectAsState()
    val letter = remember(index) { LettersRepository().letter(index) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(letter.index) {
        scope.launch { container.progressRepository.markLetterLearned(letter.index) }
        if (settings.voiceEnabled) {
            container.voicePlayer.speak(letter.soundText)
            delay(900)
            container.voicePlayer.speak(letter.phraseText)
        }
    }

    fun speak() {
        if (settings.voiceEnabled) {
            container.voicePlayer.speak(letter.soundText)
            container.voicePlayer.speak(letter.phraseText)
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        BackButton({ navController.popBackStack() }, Modifier.align(Alignment.Start))

        Text(text = letter.emoji, fontSize = 110.sp)
        Text(
            text = letter.char,
            fontSize = 180.sp,
            fontWeight = FontWeight.ExtraBold,
            color = config.onSurface
        )
        Text(
            text = letter.word,
            fontSize = 52.sp,
            fontWeight = FontWeight.Bold,
            color = config.onSurface
        )

        Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            BigButton("🔊 Повторить звук", { speak() }, Modifier.size(width = 280.dp, height = 80.dp))
            BigButton("⬅ Назад", { navController.popBackStack() }, Modifier.size(width = 220.dp, height = 80.dp))
        }
        Spacer(Modifier.height(8.dp))
    }
}
