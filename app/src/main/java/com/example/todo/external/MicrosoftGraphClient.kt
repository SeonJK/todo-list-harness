package com.example.todo.external

import java.net.HttpURLConnection
import java.net.URLEncoder
import java.net.URL
import java.nio.charset.StandardCharsets
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MicrosoftGraphClient @Inject constructor() {
    suspend fun getTodoLists(accessToken: String): List<ExternalTodoList> {
        val response = getJson(
            accessToken = accessToken,
            url = "https://graph.microsoft.com/v1.0/me/todo/lists"
        )
        return MicrosoftGraphParser.parseLists(response)
    }

    suspend fun getTasks(accessToken: String, list: ExternalTodoList): List<ExternalTodoTask> {
        val response = getJson(
            accessToken = accessToken,
            url = "https://graph.microsoft.com/v1.0/me/todo/lists/${list.id.asPathSegment()}/tasks"
        )
        return MicrosoftGraphParser.parseTasks(response, sourceListName = list.displayName)
    }

    private fun String.asPathSegment(): String = URLEncoder.encode(
        this,
        StandardCharsets.UTF_8.name()
    )

    private suspend fun getJson(accessToken: String, url: String): String = withContext(Dispatchers.IO) {
        val connection = (URL(url).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            setRequestProperty("Authorization", "Bearer $accessToken")
            setRequestProperty("Accept", "application/json")
            connectTimeout = TIMEOUT_MILLIS
            readTimeout = TIMEOUT_MILLIS
        }
        try {
            val responseCode = connection.responseCode
            val stream = if (responseCode in 200..299) {
                connection.inputStream
            } else {
                connection.errorStream
            }
            val body = stream?.bufferedReader()?.use { it.readText() }.orEmpty()
            if (responseCode !in 200..299) {
                error("Microsoft Graph 요청에 실패했습니다. ($responseCode)")
            }
            body
        } finally {
            connection.disconnect()
        }
    }

    private companion object {
        const val TIMEOUT_MILLIS = 15_000
    }
}
