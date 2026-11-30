package com.kids.azbuka.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kids.azbuka.model.ThemeConfig

/**
 * Градиентный фон темы с мягким ненавязчивым декором из эмодзи.
 */
@Composable
fun ThemedBackground(config: ThemeConfig, content: @Composable BoxScope.() -> Unit) {
    Box(
        Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(config.backgroundTop, config.backgroundBottom)
                )
            )
    ) {
        val positions = listOf(
            Alignment.TopStart, Alignment.TopEnd,
            Alignment.CenterStart, Alignment.CenterEnd,
            Alignment.BottomStart, Alignment.BottomEnd
        )
        config.decorations.take(positions.size).forEachIndexed { i, emoji ->
            Text(
                text = emoji,
                fontSize = 72.sp,
                modifier = Modifier
                    .align(positions[i])
                    .padding(24.dp)
                    .alpha(0.13f)
            )
        }
        content()
    }
}
