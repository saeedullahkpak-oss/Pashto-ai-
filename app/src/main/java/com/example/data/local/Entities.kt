package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey val id: String, // e.g. "PERSON_khushal" or UUID
    val itemId: String,
    val itemType: String, // PERSON, PLACE, ARTICLE, WORD, POETRY, SONG, STORY, AI_ANSWER
    val title: String,
    val subtitle: String,
    val content: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "chat_sessions")
data class ChatSessionEntity(
    @PrimaryKey val id: String,
    val title: String,
    val lastMessage: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val sessionId: String,
    val role: String, // "user" or "model"
    val text: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "saved_creations")
data class SavedCreationEntity(
    @PrimaryKey val id: String,
    val type: String, // "POETRY", "SONG", "STORY", "CALLIGRAPHY"
    val title: String,
    val body: String,
    val extraDetails: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "learning_progress")
data class LearningProgressEntity(
    @PrimaryKey val lessonId: String,
    val isCompleted: Boolean = false,
    val quizScore: Int = 0,
    val timestamp: Long = System.currentTimeMillis()
)
