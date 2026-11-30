package com.kids.azbuka.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.kids.azbuka.LocalAppContainer
import com.kids.azbuka.navigation.Routes
import com.kids.azbuka.theme.LocalThemeConfig
import com.kids.azbuka.ui.components.HoldOkGate

/**
 * Добрый экран «Пора отдохнуть» (при достижении лимита времени).
 * Продолжить можно только через родительскую зону.
 */
@Composable
fun RestScreen(navController: NavHostController) {
    val container = LocalAppContainer.current
    val config = LocalThemeConfig.current
    val settings by container.settingsRepository.settings.collectAsState()
    var progress by remember { mutableFloatStateOf(0f) }

    // На экране отдыха кнопка Back не выводит ребёнка обратно в игры
    BackHandler { /* остаёмся на экране отдыха */ }

    HoldOkGate(
        onUnlocked = { navController.navigate(Routes.PARENT) },
        onProgress = { progress = it }
    ) {
        Column(
            Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("🐶💤", fontSize = 130.sp)
            Text("Пора отдохнуть", fontSize = 52.sp, fontWeight = FontWeight.ExtraBold, color = config.onSurface)
            Spacer(Modifier.padding(8.dp))
            Text("Мы хорошо позанимались!", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = config.onSurface)
            Spacer(Modifier.padding(20.dp))
            Text(
                "Продолжить может взрослый: удержите кнопку ОК 3 секунды.",
                fontSize = 20.sp,
                color = config.onSurface.copy(alpha = 0.75f)
            )
        }
    }
}
