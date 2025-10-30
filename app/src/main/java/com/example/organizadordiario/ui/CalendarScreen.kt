package com.example.organizadordiario.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.organizadordiario.model.Reminder
import java.text.SimpleDateFormat
import java.util.*
import com.example.organizadordiario.repo.Repository
import kotlinx.coroutines.launch

@Composable
fun CalendarScreen(repo: Repository) {
    val scope = rememberCoroutineScope()
    var reminders by remember { mutableStateOf(listOf<Reminder>()) }

    LaunchedEffect(Unit) {
        reminders = repo.allReminders().collect { } // simple trigger to start flow; we'll fetch list instead
        val now = Calendar.getInstance()
        val start = Calendar.getInstance().apply { set(Calendar.DAY_OF_MONTH, 1); set(Calendar.HOUR_OF_DAY,0); set(Calendar.MINUTE,0); set(Calendar.SECOND,0) }.timeInMillis
        val end = Calendar.getInstance().apply { set(Calendar.DAY_OF_MONTH, getActualMaximum(Calendar.DAY_OF_MONTH)); set(Calendar.HOUR_OF_DAY,23); set(Calendar.MINUTE,59); set(Calendar.SECOND,59) }.timeInMillis
        reminders = repo.remindersBetween(start, end)
    }

    val days = (1..31).toList()
    val sdf = SimpleDateFormat("d", Locale.getDefault())
    val reminderDays = reminders.map { sdf.format(Date(it.timeMillis)).toIntOrNull() ?: 0 }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Calendario", style = MaterialTheme.typography.h6)
        Spacer(Modifier.height(16.dp))
        Column {
            for (week in days.chunked(7)) {
                Row(horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier.fillMaxWidth()) {
                    week.forEach { day ->
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.size(40.dp)) {
                            if (reminderDays.contains(day)) {
                                Canvas(modifier = Modifier.size(10.dp)) {
                                    drawCircle(Color.Red)
                                }
                            }
                            Text(day.toString())
                        }
                    }
                }
            }
        }
    }
}
