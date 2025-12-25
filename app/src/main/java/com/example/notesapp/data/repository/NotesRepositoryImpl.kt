package com.example.notesapp.data.repository

import com.example.notesapp.data.api.NotesApi
import com.example.notesapp.data.dto.CreateNoteRequestDto
import com.example.notesapp.data.mapper.toDomain
import com.example.notesapp.domain.model.Note
import com.example.notesapp.domain.repository.NotesRepository

class NotesRepositoryImpl(
    private val api: NotesApi
) : NotesRepository {

    override suspend fun getNotes(): List<Note> {
        return api.getNotes().map { it.toDomain() }
    }

    override suspend fun addNote(title: String, content: String): Note {
        return api.createNote(CreateNoteRequestDto(title, content)).toDomain()
    }
}
