package com.kids.azbuka.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.kids.azbuka.LocalAppContainer
import com.kids.azbuka.input.InputCommand
import com.kids.azbuka.model.AppSettings
import com.kids.azbuka.ui.screens.AboutScreen
import com.kids.azbuka.ui.screens.BuildWordGameScreen
import com.kids.azbuka.ui.screens.CountItemsGameScreen
import com.kids.azbuka.ui.screens.FindLetterGameScreen
import com.kids.azbuka.ui.screens.FindNumberGameScreen
import com.kids.azbuka.ui.screens.GamesScreen
import com.kids.azbuka.ui.screens.HomeScreen
import com.kids.azbuka.ui.screens.LetterDetailScreen
import com.kids.azbuka.ui.screens.LettersScreen
import com.kids.azbuka.ui.screens.NumberDetailScreen
import com.kids.azbuka.ui.screens.NumberRangeScreen
import com.kids.azbuka.ui.screens.NumbersScreen
import com.kids.azbuka.ui.screens.ParentGateScreen
import com.kids.azbuka.ui.screens.ParentZoneScreen
import com.kids.azbuka.ui.screens.ParentsGuideScreen
import com.kids.azbuka.ui.screens.RestScreen
import com.kids.azbuka.ui.screens.RewardsScreen
import com.kids.azbuka.ui.screens.SettingsScreen
import com.kids.azbuka.ui.screens.StatsScreen
import kotlinx.coroutines.delay

/**
 * Маршруты приложения.
 */
object Routes {
    const val HOME = "home"
    const val LETTERS = "letters"
    const val LETTER = "letter/{index}"
    const val NUMBERS = "numbers"
    const val NUMBER = "number/{value}"
    const val RANGE = "range"
    const val GAMES = "games"
    const val FIND_LETTER = "game/find-letter"
    const val FIND_NUMBER = "game/find-number"
    const val COUNT = "game/count"
    const val BUILD_WORD = "game/build-word"
    const val REWARDS = "rewards"
    const val PARENT_GATE = "parent-gate"
    const val PARENT = "parent"
    const val SETTINGS = "settings"
    const val STATS = "stats"
    const val GUIDE = "guide"
    const val ABOUT = "about"
    const val REST = "rest"

    fun letter(index: Int) = "letter/$index"
    fun number(value: Int) = "number/$value"
}

/**
 * Навигация + глобальная логика: лимит времени и клавиша MENU.
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val container = LocalAppContainer.current
    val settings by container.settingsRepository.settings.collectAsState(initial = AppSettings())

    // Секундомер активной сессии
    var sessionSeconds by remember { mutableLongStateOf(0L) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)
            sessionSeconds++
            container.progressRepository.addSessionSecond()
        }
    }

    // Сбрасываем секундомер при изменении лимита (например, когда родитель продлил время)
    LaunchedEffect(settings.timeLimitMinutes) {
        sessionSeconds = 0L
    }

    val limitReached =
        settings.timeLimitMinutes > 0 && sessionSeconds >= settings.timeLimitMinutes * 60L

    LaunchedEffect(limitReached) {
        if (limitReached && navController.currentDestination?.route != Routes.REST) {
            container.voicePlayer.speak("Пора отдохнуть")
            navController.navigate(Routes.REST) {
                popUpTo(Routes.HOME)
                launchSingleTop = true
            }
        } else if (!limitReached && navController.currentDestination?.route == Routes.REST) {
            navController.navigate(Routes.HOME) {
                popUpTo(Routes.HOME)
                launchSingleTop = true
            }
        }
    }

    // Клавиша MENU (или Y на геймпаде) открывает родительский гейт
    LaunchedEffect(Unit) {
        container.inputController.commands.collect { cmd ->
            if (cmd.command == InputCommand.MENU &&
                navController.currentDestination?.route != Routes.PARENT_GATE
            ) {
                navController.navigate(Routes.PARENT_GATE)
            }
        }
    }

    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) { HomeScreen(navController) }
        composable(Routes.LETTERS) { LettersScreen(navController) }
        composable(Routes.LETTER) { entry ->
            val index = entry.arguments?.getString("index")?.toIntOrNull() ?: 0
            LetterDetailScreen(navController, index)
        }
        composable(Routes.NUMBERS) { NumbersScreen(navController) }
        composable(Routes.NUMBER) { entry ->
            val value = entry.arguments?.getString("value")?.toIntOrNull() ?: 1
            NumberDetailScreen(navController, value)
        }
        composable(Routes.RANGE) { NumberRangeScreen(navController) }
        composable(Routes.GAMES) { GamesScreen(navController) }
        composable(Routes.FIND_LETTER) { FindLetterGameScreen(navController) }
        composable(Routes.FIND_NUMBER) { FindNumberGameScreen(navController) }
        composable(Routes.COUNT) { CountItemsGameScreen(navController) }
        composable(Routes.BUILD_WORD) { BuildWordGameScreen(navController) }
        composable(Routes.REWARDS) { RewardsScreen(navController) }
        composable(Routes.PARENT_GATE) { ParentGateScreen(navController) }
        composable(Routes.PARENT) { ParentZoneScreen(navController) }
        composable(Routes.SETTINGS) { SettingsScreen(navController) }
        composable(Routes.STATS) { StatsScreen(navController) }
        composable(Routes.GUIDE) { ParentsGuideScreen(navController) }
        composable(Routes.ABOUT) { AboutScreen(navController) }
        composable(Routes.REST) { RestScreen(navController) }
    }
}
