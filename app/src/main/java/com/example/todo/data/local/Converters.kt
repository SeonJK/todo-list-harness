package com.example.todo.data.local

import androidx.room.TypeConverter
import com.example.todo.domain.model.TodoPriority
import java.time.LocalDateTime

class Converters {
    @TypeConverter
    fun fromPriority(value: TodoPriority?): String? = value?.name

    @TypeConverter
    fun toPriority(value: String?): TodoPriority? = value?.let(TodoPriority::valueOf)

    @TypeConverter
    fun fromLocalDateTime(value: LocalDateTime?): String? = value?.toString()

    @TypeConverter
    fun toLocalDateTime(value: String?): LocalDateTime? = value?.let(LocalDateTime::parse)
}
