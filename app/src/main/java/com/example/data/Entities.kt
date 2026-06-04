package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entity for the Notes Disguise facade.
 * Allows the fake notes app to be fully functional, which increases credibility.
 */
@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val content: String,
    val timestamp: Long = System.currentTimeMillis(),
    val isPrivate: Boolean = false // If true, requires Note PIN (disguise security)
)

/**
 * Entity for the Couple Shared chat messages.
 */
@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val sender: String, // "HE" or "SHE"
    val senderName: String, // Customized name (e.g. "أحمد" or "سارة")
    val text: String,
    val mediaUrl: String? = null, // Path or URI of image/video
    val mediaType: String? = null, // "IMAGE" or "VIDEO"
    val timestamp: Long = System.currentTimeMillis(),
    
    // Simple 2-user reactions structure (clean and type-safe)
    val reactionHe: String? = null, // e.g. "❤️", "😍"
    val reactionShe: String? = null
)

/**
 * Entity for the Shared Memory Gallery.
 */
@Entity(tableName = "gallery_media")
data class MediaEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val mediaUrl: String, // Path or URI or standard online placeholder
    val mediaType: String, // "IMAGE" or "VIDEO"
    val timestamp: Long = System.currentTimeMillis(),
    val sender: String, // "HE" or "SHE"
    val description: String = ""
)
