package com.example.organizadordiario.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reminders")
data class Reminder(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    var title: String,
    var timeMillis: Long,
    var noteId: Long? = null,
    var repeatMillis: Long? = null,
    var done: Boolean = false
)
