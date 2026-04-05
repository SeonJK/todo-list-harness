package com.example.todo.alarm

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class RescheduleAlarmsWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted params: WorkerParameters,
    private val scheduler: TodoAlarmScheduler
) : CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        scheduler.rescheduleAll()
        return Result.success()
    }

    companion object {
        const val WORK_NAME = "todo_reschedule_alarms"
    }
}
