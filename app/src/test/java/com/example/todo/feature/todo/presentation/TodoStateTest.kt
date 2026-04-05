package com.example.todo.feature.todo.presentation

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TodoStateTest {
    @Test
    fun `canSave is true only when title is not blank and not saving`() {
        assertTrue(TodoState(title = "할 일").canSave)
        assertFalse(TodoState(title = "").canSave)
        assertFalse(TodoState(title = "할 일", isSaving = true).canSave)
    }

    @Test
    fun `hasUnsavedChanges reflects title or memo difference`() {
        assertFalse(
            TodoState(
                title = "같음",
                memo = "같음",
                originalTitle = "같음",
                originalMemo = "같음"
            ).hasUnsavedChanges
        )
        assertTrue(
            TodoState(
                title = "변경",
                memo = "같음",
                originalTitle = "이전",
                originalMemo = "같음"
            ).hasUnsavedChanges
        )
    }
}
