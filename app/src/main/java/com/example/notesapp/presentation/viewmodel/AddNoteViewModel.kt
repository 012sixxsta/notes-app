package com.example.notesapp.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesapp.domain.usecase.AddNoteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AddNoteFormState(
    val title: String = "",
    val content: String = "",
    val isSaving: Boolean = false,
    val message: String? = null
)

@HiltViewModel
class AddNoteViewModel @Inject constructor(
    private val addNote: AddNoteUseCase,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val KEY_TITLE = "title"
    private val KEY_CONTENT = "content"

    private val _form = MutableStateFlow(
        AddNoteFormState(
            title = savedStateHandle.get<String>(KEY_TITLE) ?: "",
            content = savedStateHandle.get<String>(KEY_CONTENT) ?: ""
        )
    )
    val form: StateFlow<AddNoteFormState> = _form

    fun onTitleChange(value: String) {
        savedStateHandle[KEY_TITLE] = value
        _form.value = _form.value.copy(title = value, message = null)
    }

    fun onContentChange(value: String) {
        savedStateHandle[KEY_CONTENT] = value
        _form.value = _form.value.copy(content = value, message = null)
    }

    fun save() {
        val current = _form.value
        if (current.title.isBlank() || current.content.isBlank()) {
            _form.value = current.copy(message = "Fill in title and content")
            return
        }

        _form.value = current.copy(isSaving = true, message = null)

        viewModelScope.launch {
            try {
                addNote(current.title.trim(), current.content.trim())
                savedStateHandle[KEY_TITLE] = ""
                savedStateHandle[KEY_CONTENT] = ""
                _form.value = AddNoteFormState(message = "Saved ✅")
            } catch (e: Exception) {
                _form.value = current.copy(isSaving = false, message = e.message ?: "Save failed")
            }
        }
    }
}
