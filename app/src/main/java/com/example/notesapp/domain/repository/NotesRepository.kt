package com.example.notesapp.domain.repository

import com.example.notesapp.domain.model.Note

interface NotesRepository {
    suspend fun getNotes(): List<Note>
    suspend fun addNote(title: String, content: String): Note
}
