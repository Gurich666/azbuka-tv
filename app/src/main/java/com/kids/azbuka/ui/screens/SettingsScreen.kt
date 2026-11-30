package com.kids.azbuka.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.kids.azbuka.LocalAppContainer
import com.kids.azbuka.model.ThemeMode
import com.kids.azbuka.model.TimeLimitConfig
import com.kids.azbuka.navigation.Routes
import com.kids.azbuka.theme.LocalThemeConfig
import com.kids.azbuka.ui.components.BackButton
import com.kids.azbuka.ui.components.FocusableCard
import com.kids.azbuka.ui.components.ScreenTitle
import kotlinx.coroutines.launch

/**
 * Настройки (звук, фон, диапазон, лимит времени, сброс).
 */
@Composable
fun SettingsScreen(navController: NavHostController) {
    val container = LocalAppContainer.current
    val config = LocalThemeConfig.current
    val settings by container.settingsRepository.settings.collectAsState()
    val scope = rememberCoroutineScope()
    var showResetConfirm by remember { mutableStateOf(false) }

    val themes = listOf(
        ThemeMode.AUTO, ThemeMode.ANIMALS, ThemeMode.CARS,
        ThemeMode.PRINCESSES, ThemeMode.VILLAGE, ThemeMode.FIXED
    )
    val timeLimits = TimeLimitConfig.OPTIONS

    fun cycleTheme() {
        val idx = themes.indexOf(settings.themeMode)
        val next = themes[(idx + 1) % themes.size]
        scope.launch { container.settingsRepository.setTheme(next) }
    }

    fun cycleTimeLimit() {
        val idx = timeLimits.indexOfFirst { it.minutes == settings.timeLimitMinutes }
            .let { if (it < 0) 0 else it }
        val next = timeLimits[(idx + 1) % timeLimits.size]
        scope.launch { container.settingsRepository.setTimeLimit(next.minutes) }
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            BackButton { navController.popBackStack() }
            ScreenTitle("Настройки")
        }

        SettingRow(
            "Голос",
            if (settings.voiceEnabled) "Вкл" else "Выкл"
        ) {
            scope.launch { container.settingsRepository.setVoice(!settings.voiceEnabled) }
        }

        SettingRow(
            "Звуковые эффекты",
            if (settings.soundEnabled) "Вкл" else "Выкл"
        ) {
            scope.launch { container.settingsRepository.setSound(!settings.soundEnabled) }
        }

        SettingRow("Фон", "${settings.themeMode.emoji} ${settings.themeMode.label}") { cycleTheme() }

        SettingRow(
            "Диапазон цифр",
            "${settings.rangeMin}–${settings.rangeMax}"
        ) {
            navController.navigate(Routes.RANGE)
        }

        SettingRow(
            "Время игры",
            TimeLimitConfig.labelFor(settings.timeLimitMinutes)
        ) { cycleTimeLimit() }

        SettingRow("Сбросить прогресс", "⚠") { showResetConfirm = true }
    }

    if (showResetConfirm) {
        ConfirmDialog(
            title = "Сбросить прогресс?",
            message = "Все буквы, цифры, звёздочки и наклейки будут удалены.",
            onConfirm = {
                scope.launch { container.progressRepository.reset() }
                showResetConfirm = false
            },
            onDismiss = { showResetConfirm = false }
        )
    }
}

@Composable
private fun SettingRow(label: String, value: String, onClick: () -> Unit) {
    val config = LocalThemeConfig.current
    FocusableCard(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp),
        containerColor = config.surface,
        focusColor = config.focus,
        shape = RoundedCornerShape(18.dp),
        contentPadding = 10.dp
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(label, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = config.onSurface)
            Text(value, fontSize = 22.sp, fontWeight = FontWeight.Medium, color = config.primary)
        }
    }
}

@Composable
private fun ConfirmDialog(
    title: String,
    message: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    val config = LocalThemeConfig.current
    Box(
        Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.5f)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(0.55f)
                .clip(RoundedCornerShape(24.dp))
                .background(config.surface)
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(title, fontSize = 30.sp, fontWeight = FontWeight.ExtraBold, color = config.onSurface)
            Spacer(Modifier.height(12.dp))
            Text(message, fontSize = 22.sp, color = config.onSurface)
            Spacer(Modifier.height(24.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                FocusableCard(
                    onClick = onConfirm,
                    modifier = Modifier.size(width = 180.dp, height = 64.dp),
                    containerColor = Color(0xFFFFCDD2),
                    focusColor = config.focus,
                    shape = RoundedCornerShape(18.dp),
                    contentPadding = 6.dp
                ) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Да", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = config.onSurface)
                    }
                }
                FocusableCard(
                    onClick = onDismiss,
                    modifier = Modifier.size(width = 180.dp, height = 64.dp),
                    containerColor = Color(0xFFC8E6C9),
                    focusColor = config.focus,
                    shape = RoundedCornerShape(18.dp),
                    contentPadding = 6.dp
                ) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Нет", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = config.onSurface)
                    }
                }
            }
        }
    }
}
