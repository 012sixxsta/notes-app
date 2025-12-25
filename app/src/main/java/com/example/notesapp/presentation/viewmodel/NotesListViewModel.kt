package com.example.notesapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesapp.domain.model.Note
import com.example.notesapp.domain.usecase.GetNotesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotesListViewModel @Inject constructor(
    private val getNotes: GetNotesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<List<Note>>>(UiState.Loading)
    val state: StateFlow<UiState<List<Note>>> = _state

    init {
        loadNotes()
    }

    fun loadNotes() {
        _state.value = UiState.Loading
        viewModelScope.launch {
            try {
                val notes = getNotes()
                _state.value = UiState.Success(notes)
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}

