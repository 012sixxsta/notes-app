package com.example.notesapp.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.notesapp.presentation.viewmodel.AddNoteViewModel

@Composable
fun AddNoteScreen(vm: AddNoteViewModel) {
    val form by vm.form.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Add Note", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = form.title,
            onValueChange = vm::onTitleChange,
            label = { Text("Title") },
            singleLine = true
        )
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            value = form.content,
            onValueChange = vm::onContentChange,
            label = { Text("Content") }
        )
        Spacer(Modifier.height(12.dp))

        form.message?.let {
            Text(it, color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(8.dp))
        }

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = { vm.save() },
            enabled = !form.isSaving
        ) {
            if (form.isSaving) {
                CircularProgressIndicator(
                    modifier = Modifier.size(18.dp),
                    strokeWidth = 2.dp
                )
                Spacer(Modifier.width(10.dp))
                Text("Saving...")
            } else {
                Text("Save")
            }
        }
    }
}
