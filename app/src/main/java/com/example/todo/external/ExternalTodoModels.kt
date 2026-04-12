package com.example.todo.external

data class ExternalTodoState(
    val providers: List<ExternalTodoProviderState> = defaultProviderStates(),
    val tasks: List<ExternalTodoTask> = emptyList(),
    val isLoading: Boolean = false,
    val error: ExternalTodoError? = null
) {
    val isMicrosoftConnected: Boolean
        get() = providers.any {
            it.provider == ExternalTodoProvider.MICROSOFT_TODO && it.isEnabled
        }
}

data class ExternalTodoProviderState(
    val provider: ExternalTodoProvider,
    val isEnabled: Boolean,
    val isAvailable: Boolean,
    val status: ExternalTodoProviderStatus = ExternalTodoProviderStatus.READY
)

enum class ExternalTodoProvider {
    MICROSOFT_TODO,
    SAMSUNG_REMINDER,
    APPLE_REMINDERS_CALENDAR
}

enum class ExternalTodoProviderStatus {
    READY,
    CONNECTING,
    DISABLED_UNSUPPORTED,
    ERROR
}

data class ExternalTodoList(
    val id: String,
    val displayName: String
)

data class ExternalTodoTask(
    val id: String,
    val title: String,
    val sourceListName: String,
    val status: String,
    val importance: String?,
    val dueDateText: String?
)

data class ExternalTodoError(val message: String)

fun defaultProviderStates(): List<ExternalTodoProviderState> = listOf(
    ExternalTodoProviderState(
        provider = ExternalTodoProvider.MICROSOFT_TODO,
        isEnabled = false,
        isAvailable = true
    ),
    ExternalTodoProviderState(
        provider = ExternalTodoProvider.SAMSUNG_REMINDER,
        isEnabled = false,
        isAvailable = false,
        status = ExternalTodoProviderStatus.DISABLED_UNSUPPORTED
    ),
    ExternalTodoProviderState(
        provider = ExternalTodoProvider.APPLE_REMINDERS_CALENDAR,
        isEnabled = false,
        isAvailable = false,
        status = ExternalTodoProviderStatus.DISABLED_UNSUPPORTED
    )
)
