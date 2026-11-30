package com.kids.azbuka.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.kids.azbuka.LocalAppContainer
import com.kids.azbuka.audio.Phrases
import com.kids.azbuka.data.NumbersRepository
import com.kids.azbuka.model.NumberItem
import com.kids.azbuka.model.ProgressState
import com.kids.azbuka.navigation.Routes
import com.kids.azbuka.theme.LocalThemeConfig
import com.kids.azbuka.ui.components.BackButton
import com.kids.azbuka.ui.components.DachshundProgress
import com.kids.azbuka.ui.components.FocusableCard
import com.kids.azbuka.ui.components.ScreenTitle

/**
 * Экран изучения цифр с постраничной навигацией для больших диапазонов.
 */
@Composable
fun NumbersScreen(navController: NavHostController) {
    val container = LocalAppContainer.current
    val config = LocalThemeConfig.current
    val settings by container.settingsRepository.settings.collectAsState()
    val progress by container.progressRepository.progress.collectAsState(initial = ProgressState())

    val numbers = remember(settings.rangeMin, settings.rangeMax) {
        NumbersRepository().numbers(settings.rangeMin..settings.rangeMax)
    }
    val pageSize = 24
    val pageCount = ((numbers.size + pageSize - 1) / pageSize).coerceAtLeast(1)
    var page by remember(settings.rangeMin, settings.rangeMax) { mutableIntStateOf(0) }
    val pageNumbers = numbers.drop(page * pageSize).take(pageSize)

    LaunchedEffect(Unit) {
        if (settings.voiceEnabled) container.voicePlayer.speak(Phrases.CHOOSE_NUMBER)
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            BackButton { navController.popBackStack() }
            ScreenTitle("Учим цифры")
        }
        DachshundProgress(
            progress = progress.learnedNumbers.size / numbers.size.toFloat(),
            modifier = Modifier
                .fillMaxWidth()
                .height(78.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(6),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(pageNumbers) { item ->
                NumberCard(item) { navController.navigate(Routes.number(item.value)) }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (page > 0) {
                FocusableCard({ page-- }, Modifier.size(width = 150.dp, height = 56.dp), containerColor = config.surface, focusColor = config.focus, contentPadding = 4.dp) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center, modifier = Modifier.fillMaxSize()) {
                        Text("◀ Назад", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = config.onSurface)
                    }
                }
            }
            Text(
                "Страница ${page + 1} из $pageCount",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = config.onSurface,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
            if (page < pageCount - 1) {
                FocusableCard({ page++ }, Modifier.size(width = 150.dp, height = 56.dp), containerColor = config.surface, focusColor = config.focus, contentPadding = 4.dp) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center, modifier = Modifier.fillMaxSize()) {
                        Text("Далее ▶", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = config.onSurface)
                    }
                }
            }
        }
    }
}

@Composable
private fun NumberCard(item: NumberItem, onClick: () -> Unit) {
    val config = LocalThemeConfig.current
    FocusableCard(onClick, Modifier.height(90.dp), containerColor = config.surface, focusColor = config.focus, contentPadding = 6.dp) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center, modifier = Modifier.fillMaxSize()) {
            Text(item.value.toString(), fontSize = 36.sp, fontWeight = FontWeight.ExtraBold, color = config.onSurface)
            Text(item.word, fontSize = 15.sp, color = config.onSurface)
        }
    }
}
