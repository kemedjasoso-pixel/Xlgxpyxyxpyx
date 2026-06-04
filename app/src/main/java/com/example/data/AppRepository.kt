package com.example.data

import kotlinx.coroutines.flow.Flow

class AppRepository(private val dao: AppDao) {

    // --- Notes ---
    val allNotes: Flow<List<NoteEntity>> = dao.getAllNotes()

    suspend fun insertNote(note: NoteEntity) {
        dao.insertNote(note)
    }

    suspend fun deleteNote(note: NoteEntity) {
        dao.deleteNote(note)
    }

    suspend fun deleteNoteById(noteId: Int) {
        dao.deleteNoteById(noteId)
    }


    // --- Messages ---
    val allMessages: Flow<List<MessageEntity>> = dao.getAllMessages()

    suspend fun insertMessage(message: MessageEntity) {
        dao.insertMessage(message)
    }

    suspend fun updateMessage(message: MessageEntity) {
        dao.updateMessage(message)
    }

    suspend fun updateReactionHe(msgId: Int, reaction: String?) {
        dao.updateReactionHe(msgId, reaction)
    }

    suspend fun updateReactionShe(msgId: Int, reaction: String?) {
        dao.updateReactionShe(msgId, reaction)
    }

    suspend fun deleteMessageById(msgId: Int) {
        dao.deleteMessageById(msgId)
    }


    // --- Media ---
    val allMedia: Flow<List<MediaEntity>> = dao.getAllMedia()

    suspend fun insertMedia(media: MediaEntity) {
        dao.insertMedia(media)
    }

    suspend fun deleteMedia(media: MediaEntity) {
        dao.deleteMedia(media)
    }

    suspend fun deleteMediaById(mediaId: Int) {
        dao.deleteMediaById(mediaId)
    }
}
