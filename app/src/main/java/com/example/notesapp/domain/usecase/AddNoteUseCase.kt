package com.example.notesapp.domain.usecase

import com.example.notesapp.domain.repository.NotesRepository

class AddNoteUseCase(
    private val repo: NotesRepository
) {
    suspend operator fun invoke(title: String, content: String) =
        repo.addNote(title, content)
}
