package com.example.notesapp.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.notesapp.domain.model.Note
import com.example.notesapp.presentation.viewmodel.NotesListViewModel
import com.example.notesapp.presentation.viewmodel.UiState

@Composable
fun NotesListScreen(vm: NotesListViewModel) {
    val state by vm.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Notes", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(12.dp))

        when (state) {
            UiState.Loading -> {
                Row(Modifier.fillMaxWidth()) {
                    CircularProgressIndicator()
                    Spacer(Modifier.width(12.dp))
                    Text("Loading...")
                }
            }

            is UiState.Error -> {
                val msg = (state as UiState.Error).message
                Text("Error: $msg", color = MaterialTheme.colorScheme.error)
                Spacer(Modifier.height(12.dp))
                Button(onClick = { vm.loadNotes() }) { Text("Retry") }
            }

            is UiState.Success -> {
                val notes = (state as UiState.Success<List<Note>>).data
                if (notes.isEmpty()) {
                    Text("No notes yet. Create your first one on the Add tab.")
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(notes) { note -> NoteCard(note) }
                    }
                }
            }
        }
    }
}

@Composable
private fun NoteCard(note: Note) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(Modifier.padding(12.dp)) {
            Text(note.title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(6.dp))
            Text(note.content, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(10.dp))
            Text("Created: ${note.createdAt}", style = MaterialTheme.typography.labelSmall)
        }
    }
}
