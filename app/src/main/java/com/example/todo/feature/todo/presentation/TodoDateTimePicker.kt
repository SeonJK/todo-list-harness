package com.example.todo.feature.todo.presentation

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import java.time.LocalDateTime

@Composable
fun rememberDateTimePicker(
    onDateTimeSelected: (LocalDateTime) -> Unit
): (LocalDateTime?) -> Unit {
    val context = LocalContext.current

    return remember(context, onDateTimeSelected) {
        { initialValue: LocalDateTime? ->
            val seed = initialValue ?: LocalDateTime.now()
            DatePickerDialog(
                context,
                { _, year, month, dayOfMonth ->
                    TimePickerDialog(
                        context,
                        { _, hourOfDay, minute ->
                            onDateTimeSelected(
                                LocalDateTime.of(year, month + 1, dayOfMonth, hourOfDay, minute)
                            )
                        },
                        seed.hour,
                        seed.minute,
                        true
                    ).show()
                },
                seed.year,
                seed.monthValue - 1,
                seed.dayOfMonth
            ).show()
        }
    }
}
