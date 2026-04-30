package com.example.ainotesummarizer.navigation

sealed class Screen(val route: String){
    data object Welcome: Screen("welcome")
    data object NotesList: Screen("notes_list")
    data object AddNote: Screen("add_note")
    data object NoteDetail: Screen("note_detail/{noteId}"){
        fun createRoute(noteId: Int): String{
            return "note_detail/$noteId"
        }
    }

}