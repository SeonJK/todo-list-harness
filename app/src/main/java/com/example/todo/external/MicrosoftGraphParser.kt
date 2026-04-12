package com.example.todo.external

import org.json.JSONObject

object MicrosoftGraphParser {
    fun parseLists(json: String): List<ExternalTodoList> {
        val value = JSONObject(json).optJSONArray("value") ?: return emptyList()
        return buildList {
            for (index in 0 until value.length()) {
                val item = value.optJSONObject(index) ?: continue
                val id = item.optString("id").takeIf { it.isNotBlank() } ?: continue
                val displayName = item.optString("displayName").ifBlank { "Microsoft To Do" }
                add(ExternalTodoList(id = id, displayName = displayName))
            }
        }
    }

    fun parseTasks(json: String, sourceListName: String): List<ExternalTodoTask> {
        val value = JSONObject(json).optJSONArray("value") ?: return emptyList()
        return buildList {
            for (index in 0 until value.length()) {
                val item = value.optJSONObject(index) ?: continue
                val id = item.optString("id").takeIf { it.isNotBlank() } ?: continue
                val title = item.optString("title").ifBlank { "제목 없음" }
                val dueDateText = item
                    .optJSONObject("dueDateTime")
                    ?.optString("dateTime")
                    ?.takeIf { it.isNotBlank() }
                add(
                    ExternalTodoTask(
                        id = id,
                        title = title,
                        sourceListName = sourceListName,
                        status = item.optString("status").ifBlank { "unknown" },
                        importance = item.optString("importance").takeIf { it.isNotBlank() },
                        dueDateText = dueDateText
                    )
                )
            }
        }
    }
}
