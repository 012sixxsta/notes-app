package com.example.notesapp.data.api

import com.example.notesapp.data.dto.CreateNoteRequestDto
import com.example.notesapp.data.dto.NoteDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface NotesApi {

    @GET("api/notes")
    suspend fun getNotes(): List<NoteDto>

    @POST("api/notes")
    suspend fun createNote(@Body body: CreateNoteRequestDto): NoteDto
}

