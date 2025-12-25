package com.example.notesapp.presentation.navigation

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.example.notesapp.presentation.screens.AboutScreen
import com.example.notesapp.presentation.screens.AddNoteScreen
import com.example.notesapp.presentation.screens.NotesListScreen
import com.example.notesapp.presentation.viewmodel.AddNoteViewModel
import com.example.notesapp.presentation.viewmodel.NotesListViewModel
import androidx.compose.foundation.layout.padding


@Composable
fun AppNav() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                bottomNavItems.forEach { item ->
                    val selected = currentRoute == item.route
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            modifier = Modifier.padding(padding),
            navController = navController,
            startDestination = Routes.NotesList.route
        ) {
            composable(Routes.NotesList.route) {
                val vm: NotesListViewModel = hiltViewModel()
                NotesListScreen(vm)
            }
            composable(Routes.AddNote.route) {
                val vm: AddNoteViewModel = hiltViewModel()
                AddNoteScreen(vm)
            }
            composable(Routes.About.route) {
                AboutScreen()
            }
        }
    }
}
