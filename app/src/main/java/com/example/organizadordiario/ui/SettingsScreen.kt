package com.example.organizadordiario.ui

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(context: Context = LocalContext.current) {
    var darkTheme by remember { mutableStateOf(false) }
    var notificationsEnabled by remember { mutableStateOf(true) }
    var selectedLanguage by remember { mutableStateOf("Español") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Configuración", style = MaterialTheme.typography.h6)
        Spacer(Modifier.height(16.dp))

        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Checkbox(checked = darkTheme, onCheckedChange = { darkTheme = it })
            Text("Tema oscuro") 
        }

        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Checkbox(checked = notificationsEnabled, onCheckedChange = { notificationsEnabled = it })
            Text("Notificaciones activadas") 
        }

        Spacer(Modifier.height(8.dp))

        Text("Idioma:")
        DropdownMenuDemo(selectedLanguage) { selectedLanguage = it }

        Spacer(Modifier.height(20.dp))

        Button(onClick = {
            val prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)
            prefs.edit().apply {
                putBoolean("darkTheme", darkTheme)
                putBoolean("notifications", notificationsEnabled)
                putString("language", selectedLanguage)
                apply()
            }
        }) { Text("Guardar cambios") }
    }
}

@Composable
fun DropdownMenuDemo(selected: String, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val languages = listOf("Español", "Inglés", "Francés")

    Box {
        OutlinedButton(onClick = { expanded = true }) { Text(selected) }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            languages.forEach {
                DropdownMenuItem(onClick = {
                    onSelect(it)
                    expanded = false
                }) {
                    Text(it)
                }
            }
        }
    }
}
