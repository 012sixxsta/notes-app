package com.example.notesapp.di

import com.example.notesapp.data.api.NotesApi
import com.example.notesapp.data.repository.NotesRepositoryImpl
import com.example.notesapp.domain.repository.NotesRepository
import com.example.notesapp.domain.usecase.AddNoteUseCase
import com.example.notesapp.domain.usecase.GetNotesUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideNotesRepository(api: NotesApi): NotesRepository =
        NotesRepositoryImpl(api)

    @Provides
    fun provideGetNotesUseCase(repo: NotesRepository) =
        GetNotesUseCase(repo)

    @Provides
    fun provideAddNoteUseCase(repo: NotesRepository) =
        AddNoteUseCase(repo)
}
