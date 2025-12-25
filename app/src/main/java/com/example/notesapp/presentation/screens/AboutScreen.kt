package com.example.notesapp.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AboutScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("About", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(12.dp))

        Text(
            "NotesApp — учебное приложение.\n\n" +
                    "• MVVM (data/domain/presentation/di)\n" +
                    "• Retrofit + Spring backend\n" +
                    "• BottomNavigation + 3 экрана\n" +
                    "• StateFlow + сохранение состояния\n" +
                    "• Hilt DI"
        )
    }
}
