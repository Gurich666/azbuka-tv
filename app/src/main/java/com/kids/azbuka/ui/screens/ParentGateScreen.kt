package com.kids.azbuka.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.kids.azbuka.navigation.Routes
import com.kids.azbuka.theme.LocalThemeConfig
import com.kids.azbuka.ui.components.BackButton
import com.kids.azbuka.ui.components.HoldOkGate

/**
 * Родительский гейт: удержание ОК 3 секунды.
 */
@Composable
fun ParentGateScreen(navController: NavHostController) {
    val config = LocalThemeConfig.current
    var progress by remember { mutableFloatStateOf(0f) }

    HoldOkGate(
        onUnlocked = { navController.navigate(Routes.PARENT) },
        onProgress = { progress = it }
    ) {
        Column(
            Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            BackButton({ navController.popBackStack() }, Modifier.align(Alignment.Start).padding(start = 24.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("🔒", fontSize = 90.sp)
                Text("Родительская зона", fontSize = 44.sp, fontWeight = FontWeight.ExtraBold, color = config.onSurface)
                Text("Удерживайте кнопку ОК 3 секунды", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = config.onSurface)

                Spacer(Modifier.height(28.dp))
                Box(
                    Modifier
                        .fillMaxWidth(0.5f)
                        .height(16.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.White.copy(alpha = 0.4f))
                ) {
                    Box(
                        Modifier
                            .fillMaxWidth(progress)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(8.dp))
                            .background(config.primary)
                    )
                }
                Spacer(Modifier.height(20.dp))
                Text(
                    "Для взрослых: нажмите и держите ОК (или A на геймпаде).",
                    fontSize = 18.sp,
                    color = config.onSurface.copy(alpha = 0.7f)
                )
            }
            Spacer(Modifier.size(24.dp))
        }
    }
}
