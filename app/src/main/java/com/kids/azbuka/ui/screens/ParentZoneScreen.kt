package com.kids.azbuka.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.kids.azbuka.navigation.Routes
import com.kids.azbuka.theme.LocalThemeConfig
import com.kids.azbuka.ui.components.BackButton
import com.kids.azbuka.ui.components.MenuCard
import com.kids.azbuka.ui.components.ScreenTitle

/**
 * Родительская зона — главное меню для взрослых.
 */
@Composable
fun ParentZoneScreen(navController: NavHostController) {
    val config = LocalThemeConfig.current

    Column(
        Modifier
            .fillMaxSize()
            .padding(28.dp),
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            BackButton { navController.popBackStack() }
            ScreenTitle("Родительская зона")
        }

        Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
            MenuCard("⚙️", "Настройки", { navController.navigate(Routes.SETTINGS) }, Modifier.weight(1f).height(150.dp))
            MenuCard("📊", "Статистика", { navController.navigate(Routes.STATS) }, Modifier.weight(1f).height(150.dp))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
            MenuCard("📖", "Инструкция", { navController.navigate(Routes.GUIDE) }, Modifier.weight(1f).height(150.dp))
            MenuCard("ℹ️", "О приложении", { navController.navigate(Routes.ABOUT) }, Modifier.weight(1f).height(150.dp))
        }

        Text(
            "Приложение не собирает персональные данные.",
            fontSize = 18.sp,
            color = config.onSurface.copy(alpha = 0.7f),
            fontWeight = FontWeight.Medium
        )
    }
}
