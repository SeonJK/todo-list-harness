package com.example.todo.alarm

import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.content.ContextCompat
import com.example.todo.domain.model.Todo
import com.example.todo.domain.repository.TodoRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import java.time.ZoneId
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.first

@Singleton
class AndroidTodoAlarmScheduler @Inject constructor(
    @ApplicationContext private val context: Context,
    private val repository: TodoRepository
) : TodoAlarmScheduler {
    private val alarmManager: AlarmManager =
        ContextCompat.getSystemService(context, AlarmManager::class.java) as AlarmManager

    override suspend fun sync(todo: Todo) {
        cancel(todo.id)
        val triggerTime = todo.resolveAlarmTriggerTime() ?: return
        ensureNotificationChannel()
        val triggerMillis = triggerTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
        scheduleAlarm(triggerMillis, createPendingIntent(todo))
    }

    override suspend fun cancel(todoId: Long) {
        alarmManager.cancel(createPendingIntent(todoId))
    }

    override suspend fun rescheduleAll() {
        repository.getTodos().first().forEach { sync(it) }
    }

    private fun createPendingIntent(todo: Todo): PendingIntent {
        val intent = Intent(context, TodoAlarmReceiver::class.java).apply {
            putExtra(TodoAlarmScheduler.EXTRA_TODO_ID, todo.id)
            putExtra(TodoAlarmScheduler.EXTRA_TODO_TITLE, todo.title)
        }
        return PendingIntent.getBroadcast(
            context,
            todo.id.toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    private fun createPendingIntent(todoId: Long): PendingIntent {
        val intent = Intent(context, TodoAlarmReceiver::class.java).apply {
            putExtra(TodoAlarmScheduler.EXTRA_TODO_ID, todoId)
        }
        return PendingIntent.getBroadcast(
            context,
            todoId.toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    private fun ensureNotificationChannel() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val manager = context.getSystemService(NotificationManager::class.java)
        val channel = NotificationChannel(
            TodoAlarmScheduler.CHANNEL_ID,
            "TODO 알림",
            NotificationManager.IMPORTANCE_DEFAULT
        )
        manager.createNotificationChannel(channel)
    }

    private fun scheduleAlarm(triggerMillis: Long, pendingIntent: PendingIntent) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && !alarmManager.canScheduleExactAlarms()) {
                alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerMillis, pendingIntent)
                return
            }

            alarmManager.setExactAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                triggerMillis,
                pendingIntent
            )
        } catch (_: SecurityException) {
            alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerMillis, pendingIntent)
        }
    }
}
