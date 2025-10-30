package com.example.organizadordiario.repo

import android.content.Context
import com.example.organizadordiario.data.AppDatabase
import com.example.organizadordiario.model.Note
import com.example.organizadordiario.model.Reminder
import kotlinx.coroutines.flow.Flow

class Repository(context: Context) {
    private val db = AppDatabase.getInstance(context)
    private val noteDao = db.noteDao()
    private val reminderDao = db.reminderDao()

    fun allNotes(): Flow<List<Note>> = noteDao.getAll()
    suspend fun findNote(id: Long) = noteDao.findById(id)
    suspend fun insertNote(note: Note) = noteDao.insert(note)
    suspend fun updateNote(note: Note) = noteDao.update(note)
    suspend fun deleteNote(note: Note) = noteDao.delete(note)

    fun allReminders(): Flow<List<Reminder>> = reminderDao.getAll()
    suspend fun insertReminder(r: Reminder) = reminderDao.insert(r)
    suspend fun updateReminder(r: Reminder) = reminderDao.update(r)
    suspend fun deleteReminder(r: Reminder) = reminderDao.delete(r)
    suspend fun findReminder(id: Long) = reminderDao.findById(id)
    suspend fun remindersBetween(from: Long, to: Long) = reminderDao.findBetween(from, to)
    suspend fun allRemindersList() = reminderDao.getAllList()
}
