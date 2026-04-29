package com.example.ainotesummarizer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.ainotesummarizer.data.local.NoteEntity
import com.example.ainotesummarizer.data.repository.NoteRepository
import com.example.ainotesummarizer.model.SummaryMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class NoteViewModel(
    private val repository: NoteRepository
): ViewModel(){
    val allNotes: Flow<List<NoteEntity>> = repository.allNotes
    fun saveNote(
        title: String,
        originalNote: String,
        generateResult: String,
        mode: SummaryMode,
        onSave:() -> Unit
    ){
        if(
            title.isBlank() ||
            originalNote.isBlank() ||
            generateResult.isBlank()
        ){
            return
        }

        viewModelScope.launch {
            val note = NoteEntity(
                title = title.trim(),
                originalNote =  originalNote.trim(),
                generatedResult = generateResult.trim(),
                mode = mode.name
            )
            repository.insertNote(note)
            onSave()
        }
    }
}
class NoteViewModelFactory(
    private val repository: NoteRepository
): ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NoteViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NoteViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}