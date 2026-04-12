package com.example.todo.external

import org.junit.Assert.assertEquals
import org.junit.Test

class MicrosoftGraphParserTest {
    @Test
    fun `parseLists maps Microsoft Graph todo lists`() {
        val json = """
            {
              "value": [
                { "id": "list-1", "displayName": "Tasks" },
                { "id": "list-2", "displayName": "Work" }
              ]
            }
        """.trimIndent()

        val lists = MicrosoftGraphParser.parseLists(json)

        assertEquals(2, lists.size)
        assertEquals(ExternalTodoList(id = "list-1", displayName = "Tasks"), lists[0])
        assertEquals(ExternalTodoList(id = "list-2", displayName = "Work"), lists[1])
    }

    @Test
    fun `parseTasks maps Microsoft Graph todo tasks`() {
        val json = """
            {
              "value": [
                {
                  "id": "task-1",
                  "title": "외부 할 일",
                  "status": "notStarted",
                  "importance": "high",
                  "dueDateTime": {
                    "dateTime": "2026-04-13T09:30:00.0000000",
                    "timeZone": "UTC"
                  }
                }
              ]
            }
        """.trimIndent()

        val tasks = MicrosoftGraphParser.parseTasks(json, sourceListName = "Tasks")

        assertEquals(1, tasks.size)
        assertEquals("task-1", tasks[0].id)
        assertEquals("외부 할 일", tasks[0].title)
        assertEquals("Tasks", tasks[0].sourceListName)
        assertEquals("notStarted", tasks[0].status)
        assertEquals("high", tasks[0].importance)
        assertEquals("2026-04-13T09:30:00.0000000", tasks[0].dueDateText)
    }
}
