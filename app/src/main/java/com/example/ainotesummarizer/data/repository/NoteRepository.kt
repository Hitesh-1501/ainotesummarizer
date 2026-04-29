package com.example.ainotesummarizer.data.repository

import com.example.ainotesummarizer.data.local.NoteDao
import com.example.ainotesummarizer.data.local.NoteEntity
import kotlinx.coroutines.flow.Flow

class NoteRepository(
    private val noteDao: NoteDao
){
    val allNotes: Flow<List<NoteEntity>> = noteDao.getAllNotes()

    suspend fun detNoteById(id: Int): NoteEntity?{
        return noteDao.getNoteById(id)
    }

    suspend fun insertNote(note: NoteEntity){
        noteDao.insertNote(note)
    }
    suspend fun deleteNote(note: NoteEntity){
        noteDao.deleteNote(note)
    }
}