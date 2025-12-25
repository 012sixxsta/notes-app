package com.example.notesapp.data.mapper

import com.example.notesapp.data.dto.NoteDto
import com.example.notesapp.domain.model.Note

fun NoteDto.toDomain(): Note = Note(
    id = id,
    title = title,
    content = content,
    createdAt = createdAt
)
