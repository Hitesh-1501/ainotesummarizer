package com.example.ainotesummarizer.model

data class NoteUiModel(
    val id: Int,
    val title: String,
    val originalNote: String,
    val generatedResult: String,
    val mode: SummaryMode,
    val createdDate: String
)
