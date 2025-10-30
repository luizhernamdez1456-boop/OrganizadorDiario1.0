package com.example.organizadordiario.work

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.organizadordiario.ReminderReceiver
import com.example.organizadordiario.repo.Repository

class ReminderWorker(private val context: Context, workerParams: WorkerParameters) : CoroutineWorker(context, workerParams) {
    override suspend fun doWork(): Result {
        val repo = Repository(context)
        val list = repo.allRemindersList()
        list.filter { !it.done && it.timeMillis > System.currentTimeMillis() }.forEach { r ->
            val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
            val intent = Intent(context, ReminderReceiver::class.java).apply {
                putExtra("reminderId", r.id)
                putExtra("title", r.title)
            }
            val pending = PendingIntent.getBroadcast(context, r.id.toInt(), intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
            alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, r.timeMillis, pending)
        }
        return Result.success()
    }
}
