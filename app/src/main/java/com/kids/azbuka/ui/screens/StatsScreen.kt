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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.kids.azbuka.LocalAppContainer
import com.kids.azbuka.model.ProgressState
import com.kids.azbuka.theme.LocalThemeConfig
import com.kids.azbuka.ui.components.BackButton
import com.kids.azbuka.ui.components.FocusableCard
import com.kids.azbuka.ui.components.ScreenTitle

/**
 * Статистика (обезличенная, только на устройстве).
 */
@Composable
fun StatsScreen(navController: NavHostController) {
    val container = LocalAppContainer.current
    val config = LocalThemeConfig.current
    val settings by container.settingsRepository.settings.collectAsState()
    val progress by container.progressRepository.progress.collectAsState(initial = ProgressState())

    val rangeCount = (settings.rangeMax - settings.rangeMin + 1).coerceAtLeast(1)

    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            BackButton { navController.popBackStack() }
            ScreenTitle("Статистика")
        }

        StatRow("Буквы изучены", "${progress.learnedLetters.size} из 33")
        StatRow("Цифры изучены", "${progress.learnedNumbers.size} из $rangeCount")
        StatRow("Игры пройдены", "${progress.gamesCompleted}")
        StatRow("Награды", "${progress.stars} звёзд, ${progress.stickers.size} наклеек")
        StatRow("Время в приложении", formatTime(progress.totalSessionSeconds))

        Text(
            "Данные хранятся только на этом устройстве.",
            fontSize = 18.sp,
            color = config.onSurface.copy(alpha = 0.7f)
        )
    }
}

private fun formatTime(totalSeconds: Long): String {
    val minutes = totalSeconds / 60
    val hours = minutes / 60
    val mins = minutes % 60
    return if (hours > 0) "$hours ч $mins мин" else "$mins мин"
}

@Composable
private fun StatRow(label: String, value: String) {
    val config = LocalThemeConfig.current
    FocusableCard(
        onClick = {},
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp),
        containerColor = config.surface,
        focusColor = config.focus,
        shape = androidx.compose.foundation.shape.RoundedCornerShape(18.dp),
        contentPadding = 10.dp
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(label, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = config.onSurface)
            Text(value, fontSize = 22.sp, fontWeight = FontWeight.Medium, color = config.primary)
        }
    }
}
