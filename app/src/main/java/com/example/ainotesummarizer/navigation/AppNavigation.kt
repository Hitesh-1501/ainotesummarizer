package com.example.ainotesummarizer.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ainotesummarizer.ui.screens.AddNoteScreen
import com.example.ainotesummarizer.ui.screens.NoteListScreen

@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screen.NotesList.route
    ){
        composable(route = Screen.NotesList.route){
            NoteListScreen(
                onAddNoteClick = {navController.navigate(Screen.AddNote.route)},
                onNoteClick = {noteId ->
                    // We will open note details in a later step.
                }
            )
        }
        composable(route = Screen.AddNote.route){
            AddNoteScreen(
                onBackClick = {navController.popBackStack()}
            )
        }
    }
}