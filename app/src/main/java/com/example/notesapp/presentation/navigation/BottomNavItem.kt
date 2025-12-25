package com.example.notesapp.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
)

val bottomNavItems = listOf(
    BottomNavItem(Routes.NotesList.route, "Notes", Icons.Filled.List),
    BottomNavItem(Routes.AddNote.route, "Add", Icons.Filled.Add),
    BottomNavItem(Routes.About.route, "About", Icons.Filled.Info),
)
