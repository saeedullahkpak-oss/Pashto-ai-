package com.example.ui.state

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.local.ChatMessageEntity
import com.example.data.local.ChatSessionEntity
import com.example.data.local.FavoriteEntity
import com.example.data.local.SavedCreationEntity
import com.example.data.repository.PashtoRepository
import com.example.model.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object AiChat : Screen("ai_chat")
    data object History : Screen("history")
    data object FamousPashtuns : Screen("famous_pashtuns")
    data object HistoricalPlaces : Screen("historical_places")
    data object AncientPeshawar : Screen("ancient_peshawar")
    data object Regions : Screen("regions")
    data object Culture : Screen("culture")
    data object Literature : Screen("literature")
    data object Dictionary : Screen("dictionary")
    data object Dialects : Screen("dialects")
    data object Translator : Screen("translator")
    data object WritingAssistant : Screen("writing_assistant")
    data object PoetryGenerator : Screen("poetry_generator")
    data object SongGenerator : Screen("song_generator")
    data object StoryGenerator : Screen("story_generator")
    data object LearnPashto : Screen("learn_pashto")
    data object AiQuiz : Screen("ai_quiz")
    data object VoiceAi : Screen("voice_ai")
    data object Timeline : Screen("timeline")
    data object HistoricalMap : Screen("historical_map")
    data object ResearchMode : Screen("research_mode")
    data object Calligraphy : Screen("calligraphy")
    data object Favorites : Screen("favorites")
    data object ChatHistory : Screen("chat_history")
    data object GlobalSearch : Screen("global_search")
    data object Settings : Screen("settings")
    data object KidsPashto : Screen("kids_pashto")

    // Detail screens
    data class PersonDetail(val personId: String) : Screen("person_detail")
    data class PlaceDetail(val placeId: String) : Screen("place_detail")
    data class ArticleDetail(val articleId: String) : Screen("article_detail")
}

@OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
class PashtoViewModel(application: Application) : AndroidViewModel(application) {

    val repository: PashtoRepository = PashtoRepository(AppDatabase.getInstance(application))

    // UI State
    private val _currentScreen = MutableStateFlow<Screen>(Screen.Home)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    private val _screenBackStack = MutableStateFlow<List<Screen>>(listOf(Screen.Home))

    private val _selectedLanguage = MutableStateFlow(AppLanguage.PASHTO)
    val selectedLanguage: StateFlow<AppLanguage> = _selectedLanguage.asStateFlow()

    private val _themeMode = MutableStateFlow("System") // "System", "Light", "Dark"
    val themeMode: StateFlow<String> = _themeMode.asStateFlow()

    // Favorites
    val favorites: StateFlow<List<FavoriteEntity>> = repository.getAllFavorites()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val savedCreations: StateFlow<List<SavedCreationEntity>> = repository.getAllSavedCreations()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    // Chat
    val chatSessions: StateFlow<List<ChatSessionEntity>> = repository.getAllChatSessions()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    private val _activeSessionId = MutableStateFlow<String?>(null)
    val activeSessionId: StateFlow<String?> = _activeSessionId.asStateFlow()

    val currentSessionMessages: StateFlow<List<ChatMessageEntity>> = _activeSessionId
        .flatMapLatest { id ->
            if (id == null) flowOf(emptyList())
            else repository.getMessagesForSession(id)
        }
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    private val _isAiLoading = MutableStateFlow(false)
    val isAiLoading: StateFlow<Boolean> = _isAiLoading.asStateFlow()

    private val _aiError = MutableStateFlow<String?>(null)
    val aiError: StateFlow<String?> = _aiError.asStateFlow()

    // Word of the Day (Cycles daily or randomly)
    private val _wordOfTheDay = MutableStateFlow(repository.getDictionaryWords().first())
    val wordOfTheDay: StateFlow<DictionaryWord> = _wordOfTheDay.asStateFlow()

    // Global Search State
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    init {
        // Initialize active chat session if none exists
        viewModelScope.launch {
            chatSessions.collectLatest { sessions ->
                if (sessions.isNotEmpty() && _activeSessionId.value == null) {
                    _activeSessionId.value = sessions.first().id
                }
            }
        }
    }

    fun navigateTo(screen: Screen) {
        _screenBackStack.update { it + screen }
        _currentScreen.value = screen
    }

    fun navigateBack(): Boolean {
        val currentStack = _screenBackStack.value
        if (currentStack.size > 1) {
            val newStack = currentStack.dropLast(1)
            _screenBackStack.value = newStack
            _currentScreen.value = newStack.last()
            return true
        }
        return false
    }

    fun setLanguage(lang: AppLanguage) {
        _selectedLanguage.value = lang
    }

    fun setThemeMode(mode: String) {
        _themeMode.value = mode
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    // Chat Actions
    fun createNewChat(initialMessage: String? = null) {
        viewModelScope.launch {
            val title = initialMessage?.take(30) ?: "نوې خبرې (Chat)"
            val newId = repository.createChatSession(title)
            _activeSessionId.value = newId
            if (!initialMessage.isNullOrBlank()) {
                sendMessage(initialMessage)
            }
        }
    }

    fun selectChatSession(sessionId: String) {
        _activeSessionId.value = sessionId
    }

    fun sendMessage(userText: String) {
        if (userText.isBlank()) return
        viewModelScope.launch {
            var sId = _activeSessionId.value
            if (sId == null) {
                sId = repository.createChatSession(userText.take(30))
                _activeSessionId.value = sId
            }

            repository.addChatMessage(sId, "user", userText)
            _isAiLoading.value = true
            _aiError.value = null

            val result = repository.callAi(
                prompt = userText,
                systemPrompt = "You are Pashto AI, an expert cultural, historical, and language assistant. Answer respectfully in the language requested (Pashto, Urdu, or English) with structured headings and bullet points."
            )

            _isAiLoading.value = false
            result.onSuccess { responseText ->
                repository.addChatMessage(sId, "model", responseText)
            }.onFailure { err ->
                _aiError.value = err.message ?: "Unknown error"
                repository.addChatMessage(sId, "model", "بښنه غواړم، د شبکې تېروتنه رامنځته شوه. مهرباني وکړئ بېرته هڅه وکړئ.")
            }
        }
    }

    fun deleteSession(sessionId: String) {
        viewModelScope.launch {
            repository.deleteChatSession(sessionId)
            if (_activeSessionId.value == sessionId) {
                _activeSessionId.value = null
            }
        }
    }

    fun clearAllChats() {
        viewModelScope.launch {
            repository.clearAllChatSessions()
            _activeSessionId.value = null
        }
    }

    // Favorites
    fun toggleFavorite(
        itemId: String,
        itemType: String,
        title: String,
        subtitle: String,
        content: String
    ) {
        viewModelScope.launch {
            val currentFav = favorites.value.any { it.id == "${itemType}_$itemId" }
            repository.toggleFavorite(itemId, itemType, title, subtitle, content, currentFav)
        }
    }

    fun deleteFavorite(favId: String) {
        viewModelScope.launch {
            repository.deleteFavorite(favId)
        }
    }

    fun clearAllFavorites() {
        viewModelScope.launch {
            repository.clearAllFavorites()
        }
    }

    // Ask AI About Any Specific Context
    fun askAiAboutTopic(topicTitle: String, topicContent: String) {
        val prompt = "د دې لاندې موضوع په اړه لا ډېر معلومات راکړئ او زما پوښتنو ته ځواب ووایئ:\n\nعنوان: $topicTitle\nمعلومات: $topicContent\n\nمهرباني وکړئ مهم تاریخي او ادبي ټکي په تفصیل سره بیان کړئ."
        createNewChat(prompt)
        navigateTo(Screen.AiChat)
    }
}
