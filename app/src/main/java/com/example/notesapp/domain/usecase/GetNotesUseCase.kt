package com.example.notesapp.domain.usecase

import com.example.notesapp.domain.repository.NotesRepository

class GetNotesUseCase(
    private val repo: NotesRepository
) {
    suspend operator fun invoke() = repo.getNotes()
}
