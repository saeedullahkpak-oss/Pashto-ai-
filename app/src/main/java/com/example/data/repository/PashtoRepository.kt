package com.example.data.repository

import com.example.data.ai.GeminiService
import com.example.data.local.*
import com.example.model.*
import kotlinx.coroutines.flow.Flow
import java.util.UUID

class PashtoRepository(private val database: AppDatabase) {

    // Database accessors
    fun getAllFavorites(): Flow<List<FavoriteEntity>> = database.favoritesDao().getAllFavorites()
    fun isFavorite(id: String): Flow<Boolean> = database.favoritesDao().isFavorite(id)

    suspend fun toggleFavorite(
        itemId: String,
        itemType: String,
        title: String,
        subtitle: String,
        content: String,
        currentFav: Boolean
    ) {
        val favId = "${itemType}_$itemId"
        if (currentFav) {
            database.favoritesDao().deleteFavoriteById(favId)
        } else {
            database.favoritesDao().insertFavorite(
                FavoriteEntity(
                    id = favId,
                    itemId = itemId,
                    itemType = itemType,
                    title = title,
                    subtitle = subtitle,
                    content = content
                )
            )
        }
    }

    suspend fun deleteFavorite(favId: String) {
        database.favoritesDao().deleteFavoriteById(favId)
    }

    suspend fun clearAllFavorites() {
        database.favoritesDao().clearAllFavorites()
    }

    // Chat sessions & messages
    fun getAllChatSessions(): Flow<List<ChatSessionEntity>> = database.chatDao().getAllSessions()
    fun getMessagesForSession(sessionId: String): Flow<List<ChatMessageEntity>> =
        database.chatDao().getMessagesForSession(sessionId)

    suspend fun createChatSession(title: String = "نوې خبرې (New Chat)"): String {
        val id = UUID.randomUUID().toString()
        database.chatDao().insertSession(ChatSessionEntity(id = id, title = title))
        return id
    }

    suspend fun addChatMessage(sessionId: String, role: String, text: String): Long {
        val msgId = database.chatDao().insertMessage(
            ChatMessageEntity(sessionId = sessionId, role = role, text = text)
        )
        database.chatDao().updateSessionLastMessage(sessionId, text.take(60))
        return msgId
    }

    suspend fun renameChatSession(sessionId: String, newTitle: String) {
        database.chatDao().updateSessionTitle(sessionId, newTitle)
    }

    suspend fun deleteChatSession(sessionId: String) {
        database.chatDao().deleteMessagesForSession(sessionId)
        database.chatDao().deleteSession(sessionId)
    }

    suspend fun clearAllChatSessions() {
        database.chatDao().clearAllMessages()
        database.chatDao().clearAllSessions()
    }

    // Saved creations (Poetry, Songs, Stories, Calligraphy)
    fun getAllSavedCreations(): Flow<List<SavedCreationEntity>> =
        database.savedCreationDao().getAllSavedCreations()

    suspend fun saveCreation(type: String, title: String, body: String, extra: String = "") {
        val id = UUID.randomUUID().toString()
        database.savedCreationDao().insertCreation(
            SavedCreationEntity(id = id, type = type, title = title, body = body, extraDetails = extra)
        )
    }

    suspend fun deleteSavedCreation(id: String) {
        database.savedCreationDao().deleteCreation(id)
    }

    // Learning Progress
    fun getLearningProgress(): Flow<List<LearningProgressEntity>> =
        database.learningDao().getAllProgress()

    suspend fun markLessonCompleted(lessonId: String, score: Int = 100) {
        database.learningDao().saveProgress(
            LearningProgressEntity(lessonId = lessonId, isCompleted = true, quizScore = score)
        )
    }

    // Gemini API calls
    suspend fun callAi(prompt: String, systemPrompt: String = ""): Result<String> {
        return if (systemPrompt.isNotBlank()) {
            GeminiService.generateContent(prompt, systemPrompt)
        } else {
            GeminiService.generateContent(prompt)
        }
    }

    // Static data queries
    fun getFamousPashtuns(): List<Person> = PashtoData.famousPashtuns
    fun getPersonById(id: String): Person? = PashtoData.famousPashtuns.find { it.id == id }

    fun getHistoricalPlaces(): List<Place> = PashtoData.historicalPlaces
    fun getPlaceById(id: String): Place? = PashtoData.historicalPlaces.find { it.id == id }

    fun getHistoryArticles(): List<HistoryArticle> = PashtoData.historyArticles
    fun getHistoryArticleById(id: String): HistoryArticle? = PashtoData.historyArticles.find { it.id == id }

    fun getAncientPeshawarTimeline(): List<HistoricalEvent> = PashtoData.ancientPeshawarTimeline
    fun getCultureTopics(): List<CultureTopic> = PashtoData.cultureTopics
    fun getLiteratureWorks(): List<LiteraryWork> = PashtoData.literatureItems
    fun getDictionaryWords(): List<DictionaryWord> = PashtoData.dictionaryWords
    fun getDialectEntries(): List<DialectEntry> = PashtoData.dialectEntries
    fun getRegionComparisons(): List<RegionComparison> = PashtoData.regionComparisons
    fun getLessons(): List<Lesson> = PashtoData.learningLessons
    fun getQuizQuestions(): List<QuizQuestion> = PashtoData.quizQuestions
    fun getKidsAlphabet(): List<Pair<String, String>> = PashtoData.kidsAlphabet
}
