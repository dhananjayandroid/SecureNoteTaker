package com.dynamic.smart

import com.dynamic.data.local.NoteDao
import com.dynamic.data.local.NoteEntity
import com.dynamic.logging.AppLogger
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SmartManager @Inject constructor(
    private val noteDao: NoteDao
) {
    fun processSmartAction(action: String) {
        AppLogger.d("Processing smart action: $action")
    }

    fun syncNotes() {
        AppLogger.d("Syncing notes to server via SmartManager")
    }

    fun autoTag(noteContent: String): String {
        return when {
            noteContent.contains("buy", ignoreCase = true)  -> "Shopping"
            noteContent.contains("meet", ignoreCase = true) -> "Work"
            noteContent.contains("pay", ignoreCase = true)  -> "Finance"
            else                                             -> "General"
        }
    }

    fun autoColor(noteContent: String): String {
        return when {
            noteContent.contains("buy", ignoreCase = true)  -> "#A5D6A7" // Green
            noteContent.contains("meet", ignoreCase = true) -> "#90CAF9" // Blue
            noteContent.contains("pay", ignoreCase = true)  -> "#EF9A9A" // Red
            else                                             -> "#EEEEEE" // Gray
        }
    }

    /**
     * Loads all persisted notes from the encrypted Room database.
     * Callers should map [NoteEntity] to their own UI model.
     */
    suspend fun getAllNoteEntities(): List<NoteEntity> = withContext(Dispatchers.IO) {
        try {
            noteDao.getAllNotes()
        } catch (e: Exception) {
            AppLogger.d("Error loading notes: ${e.localizedMessage}")
            emptyList()
        }
    }
}
