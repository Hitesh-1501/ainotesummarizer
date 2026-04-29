package com.example.ainotesummarizer.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ainotesummarizer.data.local.NoteDatabase
import com.example.ainotesummarizer.data.repository.NoteRepository
import com.example.ainotesummarizer.ui.screens.AddNoteScreen
import com.example.ainotesummarizer.ui.screens.NoteDetailScreen
import com.example.ainotesummarizer.ui.screens.NoteListScreen
import com.example.ainotesummarizer.viewmodel.NoteViewModel
import com.example.ainotesummarizer.viewmodel.NoteViewModelFactory

@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    val context = LocalContext.current
    val database = remember{
        NoteDatabase.getDatabase(context)
    }
    val repository = remember(database){
        NoteRepository(database.noteDao())
    }
    val noteViewModel: NoteViewModel = viewModel(
        factory = NoteViewModelFactory(repository)
    )
    val notes = noteViewModel.allNotes.collectAsState(initial = emptyList())
    NavHost(
        navController = navController,
        startDestination = Screen.NotesList.route
    ){
        composable(route = Screen.NotesList.route){
            NoteListScreen(
                notes = notes.value,
                onAddNoteClick = {navController.navigate(Screen.AddNote.route)},
                onNoteClick = {noteId ->
                   navController.navigate(Screen.NoteDetail.createRoute(noteId))
                }
            )
        }
        composable(route = Screen.AddNote.route){
            AddNoteScreen(
                onBackClick = {navController.popBackStack()},
                onSaveNote = {
                    title, originalNote, generatedResult, mode ->
                    noteViewModel.saveNote(
                        title = title,
                        originalNote = originalNote,
                        generateResult = generatedResult,
                        mode = mode,
                        onSave = {
                            navController.popBackStack()
                        }
                    )
                }
            )
        }

        composable(
            route = Screen.NoteDetail.route,
            arguments = listOf(
                navArgument("noteId"){
                    type = NavType.IntType
                }
            )
        ){backstackEntry ->
            val noteId = backstackEntry.arguments?.getInt("noteId") ?: 0
            LaunchedEffect(noteId) {
                noteViewModel.loadById(noteId)
            }
            NoteDetailScreen(
                note = noteViewModel.selectedNote.value,
                onBackClick = {navController.popBackStack()},
                onDeleteClick = {
                    noteViewModel.deleteSelectionNote(
                        onDeleted = {
                            navController.popBackStack()
                        }
                    )
                }
            )
        }
    }
}