package com.kids.azbuka.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import com.kids.azbuka.data.NumbersRepository
import com.kids.azbuka.theme.LocalThemeConfig
import com.kids.azbuka.ui.components.BackButton
import com.kids.azbuka.ui.components.BigButton
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Экран одной цифры: крупная цифра, слово, количество предметов, озвучка.
 */
@Composable
fun NumberDetailScreen(navController: NavHostController, value: Int) {
    val container = LocalAppContainer.current
    val config = LocalThemeConfig.current
    val settings by container.settingsRepository.settings.collectAsState()
    val item = remember(value) { NumbersRepository().number(value) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(item.value) {
        scope.launch { container.progressRepository.markNumberLearned(item.value) }
        if (settings.voiceEnabled) {
            container.voicePlayer.speak(item.word)
            delay(800)
            container.voicePlayer.speak(item.itemsPhrase)
        }
    }

    fun speak() {
        if (settings.voiceEnabled) {
            container.voicePlayer.speak(item.word)
            container.voicePlayer.speak(item.itemsPhrase)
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

        Text(item.word, fontSize = 56.sp, fontWeight = FontWeight.Bold, color = config.onSurface)
        Text(
            item.value.toString(),
            fontSize = 170.sp,
            fontWeight = FontWeight.ExtraBold,
            color = config.onSurface
        )
        Text(item.itemsPhrase, fontSize = 34.sp, fontWeight = FontWeight.Bold, color = config.onSurface)

        ItemEmojis(item.emoji, item.value)

        Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            BigButton("🔊 Повторить", { speak() }, Modifier.size(width = 260.dp, height = 80.dp))
            BigButton("⬅ Назад", { navController.popBackStack() }, Modifier.size(width = 220.dp, height = 80.dp))
        }
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun ItemEmojis(emoji: String, count: Int) {
    val shown = minOf(count, 20)
    val rows = (shown + 4) / 5
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        for (r in 0 until rows) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                for (c in 0 until 5) {
                    val idx = r * 5 + c
                    if (idx < shown) {
                        Text(emoji, fontSize = 38.sp)
                    } else {
                        Spacer(Modifier.size(38.dp))
                    }
                }
            }
        }
        if (count > 20) {
            Text("…", fontSize = 30.sp, fontWeight = FontWeight.Bold)
        }
    }
}
