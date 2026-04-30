package com.example.ainotesummarizer.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.ainotesummarizer.data.local.NoteEntity
import com.example.ainotesummarizer.data.repository.AiRepository
import com.example.ainotesummarizer.data.repository.NoteRepository
import com.example.ainotesummarizer.model.SummaryMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import java.lang.Exception

class NoteViewModel(
    private val repository: NoteRepository,
    private val aiRepository: AiRepository
): ViewModel(){
    val allNotes: Flow<List<NoteEntity>> = repository.allNotes

    var isGenerating = mutableStateOf(false)
        private set
    var aiError = mutableStateOf<String?>(null)
        private set

    private val _selectedNotes = mutableStateOf<NoteEntity?>(null)
    val selectedNote: State<NoteEntity?> = _selectedNotes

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

    fun loadById(noteId: Int){
        viewModelScope.launch {
            _selectedNotes.value = repository.getNoteById(noteId)
        }
    }
    fun deleteSelectionNote(onDeleted: () -> Unit){
        val note = _selectedNotes.value ?: return
        viewModelScope.launch {
            repository.deleteNote(note)
            _selectedNotes.value = null
            onDeleted()
        }
    }

    fun generateAiResult(
        text: String,
        mode: SummaryMode,
        onResult:  (String) -> Unit
    ){
       if(text.isBlank()){
           aiError.value = "Please write a note first."
           return
       }

       viewModelScope.launch {
           try {
               isGenerating.value = true
               aiError.value = null

               val result = aiRepository.generateResult(
                   text = text,
                   mode = mode
               )
               onResult(result)
           }catch (e: Exception){
               aiError.value = "Could not generate result. Check backend and internet."
           }finally {
               isGenerating.value = false
           }
       }
    }
}
class NoteViewModelFactory(
    private val repository: NoteRepository,
    private val aiRepository: AiRepository
): ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NoteViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NoteViewModel(repository,aiRepository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}