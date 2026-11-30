package com.kids.azbuka.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kids.azbuka.theme.LocalThemeConfig

/**
 * Крупная карточка меню: эмодзи + подпись.
 */
@Composable
fun MenuCard(
    emoji: String,
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    emojiSize: Int = 46,
    titleSize: Int = 20
) {
    val config = LocalThemeConfig.current
    FocusableCard(
        onClick = onClick,
        modifier = modifier,
        containerColor = config.surface,
        focusColor = config.focus
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(emoji, fontSize = emojiSize.sp)
            Spacer(Modifier.height(6.dp))
            Text(
                text = title,
                fontSize = titleSize.sp,
                fontWeight = FontWeight.Bold,
                color = config.onSurface,
                textAlign = TextAlign.Center
            )
        }
    }
}

/**
 * Большая кнопка-действие (например "Повторить", "Назад").
 */
@Composable
fun BigButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val config = LocalThemeConfig.current
    FocusableCard(
        onClick = onClick,
        modifier = modifier,
        containerColor = config.surface,
        focusColor = config.focus,
        shape = androidx.compose.foundation.shape.RoundedCornerShape(20.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = label,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = config.onSurface,
                textAlign = TextAlign.Center
            )
        }
    }
}

/**
 * Кнопка "Назад" в левом верхнем углу экрана.
 */
@Composable
fun BackButton(modifier: Modifier = Modifier, onClick: () -> Unit) {
    val config = LocalThemeConfig.current
    FocusableCard(
        onClick = onClick,
        modifier = modifier.size(width = 150.dp, height = 56.dp),
        containerColor = config.surface,
        focusColor = config.focus,
        shape = androidx.compose.foundation.shape.RoundedCornerShape(18.dp),
        contentPadding = 6.dp
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = "⬅ Назад",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = config.onSurface
            )
        }
    }
}

/**
 * Заголовок экрана.
 */
@Composable
fun ScreenTitle(text: String, modifier: Modifier = Modifier) {
    val config = LocalThemeConfig.current
    Text(
        text = text,
        fontSize = 40.sp,
        fontWeight = FontWeight.ExtraBold,
        color = config.onSurface,
        modifier = modifier.padding(horizontal = 8.dp)
    )
}
