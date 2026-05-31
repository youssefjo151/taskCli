package com.tasktracker;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

class TaskTest {

    @Test
    void constructor_shouldSetDefaults() {
        Task task = new Task(1, "buy milk");
        assertEquals(1, task.getId());
        assertEquals("buy milk", task.getDescription());
        assertEquals("todo", task.getStatus());
        assertNotNull(task.getCreatedAt());
        assertNotNull(task.getUpdatedAt());
    }

    @Test
    void setId_shouldUpdateId() {
        Task task = new Task(1, "test");
        task.setId(42);
        assertEquals(42, task.getId());
    }

    @Test
    void setDescription_shouldUpdateDescription() {
        Task task = new Task(1, "old");
        task.setDescription("new");
        assertEquals("new", task.getDescription());
    }

    @Test
    void setStatus_shouldUpdateStatus() {
        Task task = new Task(1, "test");
        task.setStatus("in-progress");
        assertEquals("in-progress", task.getStatus());
    }

    @Test
    void setCreatedAt_shouldUpdateCreatedAt() {
        Task task = new Task(1, "test");
        LocalDateTime time = LocalDateTime.of(2025, 1, 1, 0, 0);
        task.setCreatedAt(time);
        assertEquals(time, task.getCreatedAt());
    }

    @Test
    void setUpdatedAt_shouldUpdateUpdatedAt() {
        Task task = new Task(1, "test");
        LocalDateTime time = LocalDateTime.of(2025, 6, 15, 10, 30);
        task.setUpdatedAt(time);
        assertEquals(time, task.getUpdatedAt());
    }
}
