package com.example.organizadordiario.data

import androidx.room.*
import com.example.organizadordiario.model.Reminder
import kotlinx.coroutines.flow.Flow

@Dao
interface ReminderDao {
    @Query("SELECT * FROM reminders ORDER BY timeMillis ASC")
    fun getAll(): Flow<List<Reminder>>

    @Insert
    suspend fun insert(reminder: Reminder): Long

    @Update
    suspend fun update(reminder: Reminder)

    @Delete
    suspend fun delete(reminder: Reminder)

    @Query("SELECT * FROM reminders WHERE id = :id LIMIT 1")
    suspend fun findById(id: Long): Reminder?

    @Query("SELECT * FROM reminders WHERE timeMillis >= :from AND timeMillis <= :to ORDER BY timeMillis ASC")
    suspend fun findBetween(from: Long, to: Long): List<Reminder>

    @Query("SELECT * FROM reminders")
    suspend fun getAllList(): List<Reminder>
}
