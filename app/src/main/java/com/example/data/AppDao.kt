package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {

    // --- Notes (Facade Disguise) ---
    @Query("SELECT * FROM notes ORDER BY timestamp DESC")
    fun getAllNotes(): Flow<List<NoteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: NoteEntity)

    @Delete
    suspend fun deleteNote(note: NoteEntity)

    @Query("DELETE FROM notes WHERE id = :noteId")
    suspend fun deleteNoteById(noteId: Int)


    // --- Messages (Shared Love Chat) ---
    @Query("SELECT * FROM messages ORDER BY timestamp ASC")
    fun getAllMessages(): Flow<List<MessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: MessageEntity)

    @Update
    suspend fun updateMessage(message: MessageEntity)

    @Query("UPDATE messages SET reactionHe = :reaction WHERE id = :msgId")
    suspend fun updateReactionHe(msgId: Int, reaction: String?)

    @Query("UPDATE messages SET reactionShe = :reaction WHERE id = :msgId")
    suspend fun updateReactionShe(msgId: Int, reaction: String?)

    @Query("DELETE FROM messages WHERE id = :msgId")
    suspend fun deleteMessageById(msgId: Int)


    // --- Gallery (Shared Media Memories) ---
    @Query("SELECT * FROM gallery_media ORDER BY timestamp DESC")
    fun getAllMedia(): Flow<List<MediaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedia(media: MediaEntity)

    @Delete
    suspend fun deleteMedia(media: MediaEntity)

    @Query("DELETE FROM gallery_media WHERE id = :mediaId")
    suspend fun deleteMediaById(mediaId: Int)
}
