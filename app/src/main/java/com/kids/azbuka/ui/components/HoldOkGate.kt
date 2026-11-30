package com.kids.azbuka.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Родительский гейт: вход только после удержания кнопки ОК 3 секунды.
 * Ребёнок 4 лет не сможет удержать кнопку случайно, а взрослый легко войдёт.
 */
@Composable
fun HoldOkGate(
    onUnlocked: () -> Unit,
    onProgress: (Float) -> Unit,
    holdMillis: Long = 3000L,
    content: @Composable BoxScope.() -> Unit
) {
    val scope = rememberCoroutineScope()
    var holdJob by remember { mutableStateOf<Job?>(null) }
    var unlocked by remember { mutableStateOf(false) }

    LaunchedEffect(unlocked) {
        if (unlocked) {
            unlocked = false
            onProgress(0f)
            onUnlocked()
        }
    }

    Box(
        Modifier
            .fillMaxSize()
            .onPreviewKeyEvent { event ->
                val isOk = event.key == Key.DirectionCenter ||
                    event.key == Key.Enter ||
                    event.key == Key.NumPadEnter
                if (isOk) {
                    if (event.type == KeyEventType.KeyDown) {
                        holdJob?.cancel()
                        holdJob = scope.launch {
                            val start = System.currentTimeMillis()
                            while (true) {
                                delay(50)
                                val p = ((System.currentTimeMillis() - start) / holdMillis.toFloat())
                                    .coerceIn(0f, 1f)
                                onProgress(p)
                                if (p >= 1f) {
                                    unlocked = true
                                    break
                                }
                            }
                        }
                    } else if (event.type == KeyEventType.KeyUp) {
                        holdJob?.cancel()
                        holdJob = null
                        onProgress(0f)
                    }
                    true
                } else {
                    false
                }
            }
    ) {
        content()
    }
}
