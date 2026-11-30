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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.kids.azbuka.LocalAppContainer
import com.kids.azbuka.audio.Phrases
import com.kids.azbuka.navigation.Routes
import com.kids.azbuka.theme.LocalThemeConfig
import com.kids.azbuka.ui.components.BackButton
import com.kids.azbuka.ui.components.BigButton
import com.kids.azbuka.ui.components.FocusableCard
import com.kids.azbuka.ui.components.ScreenTitle
import kotlinx.coroutines.launch

/**
 * Экран выбора диапазона цифр.
 */
@Composable
fun NumberRangeScreen(navController: NavHostController) {
    val container = LocalAppContainer.current
    val config = LocalThemeConfig.current
    val settings by container.settingsRepository.settings.collectAsState()
    val scope = rememberCoroutineScope()

    var customMin by remember { mutableIntStateOf(settings.rangeMin.coerceIn(1, 100)) }
    var customMax by remember { mutableIntStateOf(settings.rangeMax.coerceIn(1, 100)) }

    LaunchedEffect(Unit) {
        if (settings.voiceEnabled) container.voicePlayer.speak(Phrases.CHOOSE_RANGE)
    }

    fun apply(min: Int, max: Int) {
        scope.launch { container.settingsRepository.setRange(min, max) }
        navController.navigate(Routes.NUMBERS) {
            popUpTo(Routes.HOME)
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(28.dp),
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            BackButton { navController.popBackStack() }
            ScreenTitle("Выбери диапазон цифр")
        }

        Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
            PresetCard("1–10", Modifier.weight(1f).height(110.dp)) { apply(1, 10) }
            PresetCard("1–20", Modifier.weight(1f).height(110.dp)) { apply(1, 20) }
            PresetCard("1–50", Modifier.weight(1f).height(110.dp)) { apply(1, 50) }
            PresetCard("1–100", Modifier.weight(1f).height(110.dp)) { apply(1, 100) }
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Свой диапазон", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = config.onSurface)
            Spacer(Modifier.height(12.dp))
            StepperRow("От", customMin, { customMin = (customMin - 1).coerceAtLeast(1) }, { customMin = (customMin + 1).coerceAtMost(customMax) })
            Spacer(Modifier.height(8.dp))
            StepperRow("До", customMax, { customMax = (customMax - 1).coerceAtLeast(customMin) }, { customMax = (customMax + 1).coerceAtMost(100) })
            Spacer(Modifier.height(16.dp))
            BigButton("Показать эти цифры", { apply(customMin, customMax) }, Modifier.size(width = 320.dp, height = 72.dp))
        }
    }
}

@Composable
private fun PresetCard(label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    val config = LocalThemeConfig.current
    FocusableCard(onClick, modifier, containerColor = config.surface, focusColor = config.focus) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center, modifier = Modifier.fillMaxSize()) {
            Text(label, fontSize = 30.sp, fontWeight = FontWeight.Bold, color = config.onSurface)
        }
    }
}

@Composable
private fun StepperRow(label: String, value: Int, onMinus: () -> Unit, onPlus: () -> Unit) {
    val config = LocalThemeConfig.current
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(label, fontSize = 26.sp, fontWeight = FontWeight.Bold, color = config.onSurface)
        FocusableCard(onMinus, Modifier.size(64.dp), containerColor = config.surface, focusColor = config.focus, contentPadding = 0.dp) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center, modifier = Modifier.fillMaxSize()) {
                Text("−", fontSize = 36.sp, fontWeight = FontWeight.Bold, color = config.onSurface)
            }
        }
        Text(value.toString(), fontSize = 40.sp, fontWeight = FontWeight.ExtraBold, color = config.onSurface)
        FocusableCard(onPlus, Modifier.size(64.dp), containerColor = config.surface, focusColor = config.focus, contentPadding = 0.dp) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center, modifier = Modifier.fillMaxSize()) {
                Text("+", fontSize = 36.sp, fontWeight = FontWeight.Bold, color = config.onSurface)
            }
        }
    }
}
