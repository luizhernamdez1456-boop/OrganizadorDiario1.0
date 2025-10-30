package com.example.organizadordiario

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.organizadordiario.repo.Repository
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.filled.Edit
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.launch

@Composable
fun MainScreen(repo: Repository, navController: NavController) {
    val scope = rememberCoroutineScope()
    val notes by repo.allNotes().collectAsState(initial = emptyList())
    val reminders by repo.allReminders().collectAsState(initial = emptyList())

    var newNoteTitle by remember { mutableStateOf("") }
    var newNoteContent by remember { mutableStateOf("") }
    val context = LocalContext.current

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Text("Organizador Diario", style = MaterialTheme.typography.h6)
            Row {
                IconButton(onClick = { navController.navigate("calendar") }) { Icon(Icons.Default.CalendarToday, contentDescription = "Calendario") }
                IconButton(onClick = { navController.navigate("settings") }) { Icon(Icons.Default.Settings, contentDescription = "Config") }
            }
        }

        OutlinedTextField(value = newNoteTitle, onValueChange = { newNoteTitle = it }, label = { Text("Título") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = newNoteContent, onValueChange = { newNoteContent = it }, label = { Text("Contenido") }, modifier = Modifier.fillMaxWidth().height(120.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            Button(onClick = {
                if (newNoteTitle.isNotBlank() || newNoteContent.isNotBlank()) {
                    scope.launch {
                        repo.insertNote(com.example.organizadordiario.model.Note(title = newNoteTitle, content = newNoteContent))
                        newNoteTitle = ""
                        newNoteContent = ""
                    }
                }
            }) { Icon(Icons.Default.Add, contentDescription = "Guardar"); Text(" Guardar") }
        }

        Spacer(Modifier.height(12.dp))
        Text("Notas guardadas", style = MaterialTheme.typography.h6)

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(notes.size) { idx ->
                val item = notes[idx]
                Card(modifier = Modifier.fillMaxWidth().padding(4.dp).clickable { /* navigate to edit later */ }) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Text(item.title, style = MaterialTheme.typography.subtitle1)
                            IconButton(onClick = { /* edit */ }) { Icon(Icons.Default.Edit, contentDescription = "Editar") }
                        }
                        Text(item.content, style = MaterialTheme.typography.body2)
                    }
                }
            }
        }

        Spacer(Modifier.height(8.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Button(onClick = {
                // Crear recordatorio demo a 1 minuto
                val calendar = java.util.Calendar.getInstance().apply { add(java.util.Calendar.MINUTE, 1) }
                val millis = calendar.timeInMillis
                scope.launch {
                    val id = repo.insertReminder(com.example.organizadordiario.model.Reminder(title = "Recordatorio rápido", timeMillis = millis))
                    scheduleAlarm(context, id, "Recordatorio rápido", millis)
                }
            }) { Text("Crear recordatorio demo (1 min)") }

            Button(onClick = {
                scope.launch {
                    reminders.forEach { repo.deleteReminder(it); cancelAlarm(context, it.id) }
                }
            }) { Text("Borrar recordatorios") }
        }
    }
}
