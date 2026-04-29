package com.example.ainotesummarizer.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.ainotesummarizer.model.SummaryMode
@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val originalNote: String,
    val generatedResult: String,
    val mode: String,
    val createdAt: Long = System.currentTimeMillis()
)
