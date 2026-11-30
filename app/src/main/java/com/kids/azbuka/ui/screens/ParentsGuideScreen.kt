package com.kids.azbuka.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
 * Инструкция для родителей.
 */
@Composable
fun ParentsGuideScreen(navController: NavHostController) {
    val config = LocalThemeConfig.current

    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            BackButton { navController.popBackStack() }
            ScreenTitle("Инструкция для родителей")
        }

        Column(
            Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(top = 12.dp)
        ) {
            Section("Как управлять пультом")
            Paragraph("Перемещайтесь по экрану кнопками вверх/вниз/влево/вправо. Выбирайте карточку кнопкой ОК. Возвращайтесь кнопкой Назад. На геймпаде: крестовина — навигация, A — ОК, B — Назад.")

            Section("Как выбрать диапазон цифр")
            Paragraph("Откройте «Родителям» (удерживайте ОК 3 секунды), затем «Настройки» → «Диапазон цифр». Выберите готовый диапазон или настройте свой (от 1 до 100).")

            Section("Как ограничить время")
            Paragraph("В «Настройках» выберите пункт «Время игры» и нажимайте ОК, пока не появится нужный лимит: 5, 10, 15, 20, 30 минут или «Без ограничения».")

            Section("Как сбросить прогресс")
            Paragraph("В «Настройках» выберите «Сбросить прогресс» и подтвердите кнопкой «Да». Действие нельзя отменить.")

            Section("Как выбрать фон")
            Paragraph("В «Настройках» выберите «Фон». Варианты: Автоматически, Животные, Машинки, Принцессы, Деревенская, Один фон.")

            Section("Озвучка")
            Paragraph("Приложение использует встроенный голос устройства (русский). Если голос не включён или недоступен, вы увидите подсказку, а приложение продолжит работать.")
        }
    }
}

@Composable
private fun Section(text: String) {
    val config = LocalThemeConfig.current
    Text(
        text,
        fontSize = 24.sp,
        fontWeight = FontWeight.ExtraBold,
        color = config.onSurface,
        modifier = Modifier.padding(top = 16.dp, bottom = 6.dp)
    )
}

@Composable
private fun Paragraph(text: String) {
    val config = LocalThemeConfig.current
    Text(
        text,
        fontSize = 20.sp,
        color = config.onSurface,
        lineHeight = 28.sp
    )
}
