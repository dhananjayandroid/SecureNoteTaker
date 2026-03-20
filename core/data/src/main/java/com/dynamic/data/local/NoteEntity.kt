package com.dynamic.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val content: String,
    val title: String = "",
    val tag: String = "",
    val color: String = "",
    val isPinned: Boolean = false,
    val lastModified: Long = System.currentTimeMillis()
)
