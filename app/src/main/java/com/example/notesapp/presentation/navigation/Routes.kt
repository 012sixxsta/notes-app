package com.example.notesapp.presentation.navigation

sealed class Routes(val route: String) {
    data object NotesList : Routes("notes_list")
    data object AddNote : Routes("add_note")
    data object About : Routes("about")
}
