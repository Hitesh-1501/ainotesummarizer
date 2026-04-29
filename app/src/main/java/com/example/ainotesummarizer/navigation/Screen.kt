package com.example.ainotesummarizer.navigation

sealed class Screen(val route: String){
    data object NotesList: Screen("notes_list")
    data object AddNote: Screen("add_note")

}