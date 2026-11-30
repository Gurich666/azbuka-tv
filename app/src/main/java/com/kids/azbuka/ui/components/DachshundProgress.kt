package com.kids.azbuka.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Шкала прогресса в виде длинной милой таксы.
 * Тело закрашивается по мере прогресса, голова и хвост фиксированы.
 */
@Composable
fun DachshundProgress(
    progress: Float,
    modifier: Modifier = Modifier,
    bodyColor: Color = Color(0xFF8D6E63),
    trackColor: Color = Color(0xFFFFECB3),
    showPercent: Boolean = true
) {
    val target = progress.coerceIn(0f, 1f)
    val animated by animateFloatAsState(
        targetValue = target,
        animationSpec = tween(700),
        label = "dachshund"
    )

    Column(modifier = modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            // Голова
            Text("🐶", fontSize = 44.sp)
            Spacer(Modifier.width(2.dp))

            // Тело: дорожка + заполнение
            Column(Modifier.weight(1f)) {
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(26.dp)
                        .clip(RoundedCornerShape(13.dp))
                        .background(trackColor)
                ) {
                    Box(
                        Modifier
                            .fillMaxWidth(animated)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(13.dp))
                            .background(bodyColor)
                    )
                }
                // Лапки
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    repeat(4) {
                        Box(
                            Modifier
                                .size(width = 12.dp, height = 14.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(bodyColor)
                        )
                    }
                }
            }

            Spacer(Modifier.width(2.dp))
            // Хвост
            Text("🐾", fontSize = 28.sp)
        }

        if (showPercent) {
            Spacer(Modifier.height(4.dp))
            Text(
                text = "${(target * 100).toInt()}%",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = bodyColor
            )
        }
    }
}
