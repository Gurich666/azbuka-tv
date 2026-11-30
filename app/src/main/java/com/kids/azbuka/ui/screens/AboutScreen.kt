package com.kids.azbuka.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.kids.azbuka.theme.LocalThemeConfig
import com.kids.azbuka.ui.components.BackButton
import com.kids.azbuka.ui.components.ScreenTitle

/**
 * Экран «О приложении».
 */
@Composable
fun AboutScreen(navController: NavHostController) {
    val config = LocalThemeConfig.current

    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            BackButton { navController.popBackStack() }
            ScreenTitle("О приложении")
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxSize()) {
            Text("📚", fontSize = 90.sp)
            Text("Азбука и Цифры", fontSize = 42.sp, fontWeight = FontWeight.ExtraBold, color = config.onSurface)
            Text("Версия 1.0", fontSize = 24.sp, color = config.onSurface)
            Text(
                "Обучающее приложение для детей 4 лет: русские буквы и цифры в игровой форме.",
                fontSize = 22.sp,
                color = config.onSurface,
                modifier = Modifier.padding(horizontal = 60.dp, vertical = 16.dp)
            )
            Text(
                "Работает офлайн, без рекламы, без встроенных покупок и без внешних ссылок.",
                fontSize = 20.sp,
                color = config.onSurface.copy(alpha = 0.85f),
                modifier = Modifier.padding(horizontal = 60.dp)
            )
            Text(
                "🔒 Приложение не собирает персональные данные.",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = config.primary,
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}
