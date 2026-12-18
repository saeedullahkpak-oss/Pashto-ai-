package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.*
import com.example.ui.state.PashtoViewModel
import com.example.ui.state.Screen
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: PashtoViewModel = viewModel()
            val currentLanguage by viewModel.selectedLanguage.collectAsState()
            val currentScreen by viewModel.currentScreen.collectAsState()

            MyApplicationTheme {
                CompositionLocalProvider(LocalLayoutDirection provides currentLanguage.layoutDirection) {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        BackHandler(enabled = currentScreen != Screen.Home) {
                            viewModel.navigateBack()
                        }

                        AnimatedContent(
                            targetState = currentScreen,
                            transitionSpec = { fadeIn() togetherWith fadeOut() },
                            label = "ScreenTransition"
                        ) { screen ->
                            when (screen) {
                                is Screen.Home -> HomeScreen(viewModel = viewModel)
                                is Screen.AiChat -> AiChatScreen(viewModel = viewModel)
                                is Screen.History -> HistoryScreen(viewModel = viewModel)
                                is Screen.FamousPashtuns -> FamousPashtunsScreen(viewModel = viewModel)
                                is Screen.HistoricalPlaces -> HistoricalPlacesScreen(viewModel = viewModel)
                                is Screen.AncientPeshawar -> AncientPeshawarScreen(viewModel = viewModel)
                                is Screen.Regions -> RegionsScreen(viewModel = viewModel)
                                is Screen.Culture -> CultureScreen(viewModel = viewModel)
                                is Screen.Literature -> LiteratureScreen(viewModel = viewModel)
                                is Screen.Dictionary -> DictionaryScreen(viewModel = viewModel)
                                is Screen.Dialects -> DialectsScreen(viewModel = viewModel)
                                is Screen.Translator -> TranslatorScreen(viewModel = viewModel)
                                is Screen.WritingAssistant -> WritingAssistantScreen(viewModel = viewModel)
                                is Screen.PoetryGenerator -> PoetryGeneratorScreen(viewModel = viewModel)
                                is Screen.SongGenerator -> SongGeneratorScreen(viewModel = viewModel)
                                is Screen.StoryGenerator -> StoryGeneratorScreen(viewModel = viewModel)
                                is Screen.LearnPashto -> LearnPashtoScreen(viewModel = viewModel)
                                is Screen.AiQuiz -> AiQuizScreen(viewModel = viewModel)
                                is Screen.VoiceAi -> VoiceAiScreen(viewModel = viewModel)
                                is Screen.Timeline -> TimelineScreen(viewModel = viewModel)
                                is Screen.HistoricalMap -> HistoricalMapScreen(viewModel = viewModel)
                                is Screen.ResearchMode -> ResearchModeScreen(viewModel = viewModel)
                                is Screen.Calligraphy -> CalligraphyScreen(viewModel = viewModel)
                                is Screen.KidsPashto -> KidsPashtoScreen(viewModel = viewModel)
                                is Screen.Favorites -> FavoritesScreen(viewModel = viewModel)
                                is Screen.ChatHistory -> ChatHistoryScreen(viewModel = viewModel)
                                is Screen.GlobalSearch -> GlobalSearchScreen(viewModel = viewModel)
                                is Screen.Settings -> SettingsScreen(viewModel = viewModel)
                                else -> HomeScreen(viewModel = viewModel)
                            }
                        }
                    }
                }
            }
        }
    }
}
