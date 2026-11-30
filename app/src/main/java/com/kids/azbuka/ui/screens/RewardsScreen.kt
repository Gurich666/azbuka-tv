package com.kids.azbuka.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.kids.azbuka.LocalAppContainer
import com.kids.azbuka.data.RewardCatalog
import com.kids.azbuka.data.WordPuzzleRepository
import com.kids.azbuka.model.ProgressState
import com.kids.azbuka.theme.LocalThemeConfig
import com.kids.azbuka.ui.components.BackButton
import com.kids.azbuka.ui.components.DachshundProgress
import com.kids.azbuka.ui.components.ScreenTitle

/**
 * Экран наград и прогресса.
 */
@Composable
fun RewardsScreen(navController: NavHostController) {
    val container = LocalAppContainer.current
    val config = LocalThemeConfig.current
    val settings by container.settingsRepository.settings.collectAsState()
    val progress by container.progressRepository.progress.collectAsState(initial = ProgressState())
    val rewards = remember { RewardCatalog.all }
    val wordRepo = remember { WordPuzzleRepository() }

    val rangeCount = (settings.rangeMax - settings.rangeMin + 1).coerceAtLeast(1)
    val overall = (
        progress.learnedLetters.size / 33f +
            progress.learnedNumbers.size / rangeCount.toFloat()
        ) / 2f

    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            BackButton { navController.popBackStack() }
            ScreenTitle("Твои награды")
        }

        DachshundProgress(
            progress = overall,
            modifier = Modifier
                .fillMaxWidth()
                .height(84.dp)
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("⭐", fontSize = 56.sp)
            Text(
                "  ${progress.stars}",
                fontSize = 56.sp,
                fontWeight = FontWeight.ExtraBold,
                color = config.onSurface
            )
            Text(" звёздочек", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = config.onSurface)
        }

        Text("Коллекция наклеек", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = config.onSurface)

        LazyVerticalGrid(
            columns = GridCells.Fixed(6),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(rewards) { reward ->
                val earned = reward.id in progress.stickers
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        reward.emoji,
                        fontSize = 40.sp,
                        modifier = Modifier.alpha(if (earned) 1f else 0.25f)
                    )
                    Text(
                        reward.name,
                        fontSize = 13.sp,
                        color = if (earned) config.onSurface else config.onSurface.copy(alpha = 0.35f)
                    )
                }
            }
        }

        Spacer(Modifier.height(8.dp))
        Text(
            "Собранные слова: " + progress.wordsBuilt.joinToString(" ") { wordRepo.emojiFor(it) },
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = config.onSurface
        )
        Text("Ты молодец!", fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = config.primary)
    }
}
