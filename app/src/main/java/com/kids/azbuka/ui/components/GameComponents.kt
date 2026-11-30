package com.kids.azbuka.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kids.azbuka.theme.LocalThemeConfig
import kotlinx.coroutines.delay

/**
 * Карточка-вариант ответа в играх (крупная буква или цифра).
 */
@Composable
fun OptionCard(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    fontSize: Int = 52,
    enabled: Boolean = true
) {
    val config = LocalThemeConfig.current
    FocusableCard(
        onClick = onClick,
        modifier = modifier,
        containerColor = config.surface,
        focusColor = config.focus
    ) {
        Box(
            Modifier
                .fillMaxSize()
                .then(if (enabled) Modifier else Modifier),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                fontSize = fontSize.sp,
                fontWeight = FontWeight.ExtraBold,
                color = if (enabled) config.onSurface else config.onSurface.copy(alpha = 0.25f)
            )
        }
    }
}

/**
 * Добрая анимация похвалы со звёздочками. Автоматически завершается.
 */
@Composable
fun Celebration(
    message: String,
    emoji: String = "⭐",
    onFinished: () -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.3f,
        animationSpec = tween(420),
        label = "celebrateScale"
    )

    LaunchedEffect(Unit) {
        visible = true
        delay(1700)
        onFinished()
    }

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = emoji,
                fontSize = 110.sp,
                modifier = Modifier.graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = message,
                fontSize = 46.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                listOf("⭐", "🌟", "⭐").forEach { s ->
                    Text(
                        text = s,
                        fontSize = 44.sp,
                        modifier = Modifier.graphicsLayer {
                            scaleX = scale
                            scaleY = scale
                        }
                    )
                }
            }
        }
    }
}
