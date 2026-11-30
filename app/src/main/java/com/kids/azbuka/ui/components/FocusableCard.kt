package com.kids.azbuka.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.kids.azbuka.theme.LocalThemeConfig

/**
 * Фокусируемая карточка с очень заметным фокусом:
 * рамка + увеличение + подсветка + тень.
 * Активация — кнопка OK пульта / A геймпада (D-pad center / Enter).
 */
@Composable
fun FocusableCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(24.dp),
    containerColor: Color = LocalThemeConfig.current.surface,
    focusColor: Color = LocalThemeConfig.current.focus,
    contentPadding: Dp = 16.dp,
    content: @Composable BoxScope.() -> Unit
) {
    var focused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (focused) 1.07f else 1f,
        animationSpec = tween(170),
        label = "cardScale"
    )
    val borderWidth by animateDpAsState(
        targetValue = if (focused) 6.dp else 2.dp,
        animationSpec = tween(170),
        label = "cardBorder"
    )
    val elevation by animateDpAsState(
        targetValue = if (focused) 16.dp else 6.dp,
        animationSpec = tween(170),
        label = "cardElevation"
    )

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .shadow(
                elevation = elevation,
                shape = shape,
                spotColor = if (focused) focusColor else Color(0x33000000),
                ambientColor = Color(0x22000000)
            )
            .clip(shape)
            .background(containerColor)
            .border(
                width = borderWidth,
                color = if (focused) focusColor else Color.White.copy(alpha = 0.5f),
                shape = shape
            )
            .onFocusChanged { focused = it.isFocused }
            .clickable(onClick = onClick)
            .padding(contentPadding),
        content = content
    )
}
