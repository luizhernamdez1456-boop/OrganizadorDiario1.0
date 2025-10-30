package com.example.organizadordiario.ui

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.organizadordiario.model.Reminder
import com.example.organizadordiario.repo.Repository
import kotlinx.coroutines.launch
import java.util.*
import com.example.organizadordiario.scheduleRepeatingAlarm
import com.example.organizadordiario.scheduleAlarm

@Composable
fun ReminderCreateScreen(repo: Repository, onDone: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var title by remember { mutableStateOf("") }
    var selectedTime by remember { mutableStateOf(System.currentTimeMillis()) }
    var repeat by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Nuevo Recordatorio", style = MaterialTheme.typography.h6)
        OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Título") }, modifier = Modifier.fillMaxWidth())

        val cal = Calendar.getInstance()

        Button(onClick = {
            DatePickerDialog(context, { _, y, m, d ->
                TimePickerDialog(context, { _, h, min ->
                    cal.set(y, m, d, h, min)
                    selectedTime = cal.timeInMillis
                }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), true).show()
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
        }) { Text("Elegir fecha y hora") }

        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Checkbox(checked = repeat, onCheckedChange = { repeat = it })
            Text("Repetir cada día")
        }

        Button(onClick = {
            if (title.isNotBlank()) {
                scope.launch {
                    val reminder = Reminder(title = title, timeMillis = selectedTime)
                    val id = repo.insertReminder(reminder)
                    scheduleAlarm(context, id, title, selectedTime)
                    if (repeat) scheduleRepeatingAlarm(context, id, title, selectedTime)
                    onDone()
                }
            }
        }) { Text("Guardar Recordatorio") }
    }
}
