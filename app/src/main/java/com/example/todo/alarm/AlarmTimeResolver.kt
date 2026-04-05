package com.example.todo.alarm

import com.example.todo.domain.model.Todo
import java.time.LocalDateTime

fun Todo.resolveAlarmTriggerTime(now: LocalDateTime = LocalDateTime.now()): LocalDateTime? {
    if (!isAlarmEnabled || isCompleted) return null
    val triggerTime = alarmTime ?: dueDate?.minusHours(1)
    return triggerTime?.takeIf { it.isAfter(now) }
}
