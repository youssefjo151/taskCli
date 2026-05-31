package com.tasktracker;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Path;

class TaskManagerTest {

    @TempDir
    Path tempDir;

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private TaskManager manager;
    private String originalFilePath;

    @BeforeEach
    void setUp() throws IOException {
        originalFilePath = tempDir.resolve("tasks.json").toString();
        JsonFileHandler.setTestFilePath(originalFilePath);
        JsonFileHandler.initFile();
        manager = new TaskManager();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        JsonFileHandler.setTestFilePath("tasks.json");
    }

    @Test
    void addTask_shouldPrintSuccessMessage() throws IOException {
        manager.addTask("test task");
        assertTrue(outContent.toString().contains("Task added successfully"));
        assertTrue(outContent.toString().contains("ID: 1"));
    }

    @Test
    void updateTask_shouldUpdateDescription() throws IOException {
        manager.addTask("original");
        outContent.reset();
        manager.updateTask(1, "updated");
        assertTrue(outContent.toString().contains("Task updated successfully"));
    }

    @Test
    void updateTask_shouldPrintNotFound() throws IOException {
        manager.updateTask(999, "nope");
        assertTrue(outContent.toString().contains("Task not found"));
    }

    @Test
    void deleteTask_shouldRemoveTask() throws IOException {
        manager.addTask("to delete");
        outContent.reset();
        manager.deleteTask(1);
        assertTrue(outContent.toString().contains("Task deleted successfully"));

        outContent.reset();
        manager.listTasks(null);
        assertTrue(outContent.toString().contains("No tasks found"));
    }

    @Test
    void deleteTask_shouldPrintNotFound() throws IOException {
        manager.deleteTask(999);
        assertTrue(outContent.toString().contains("Task not found"));
    }

    @Test
    void markTask_shouldUpdateStatus() throws IOException {
        manager.addTask("task");
        outContent.reset();
        manager.markTask(1, "done");
        assertTrue(outContent.toString().contains("Task marked as done"));
    }

    @Test
    void listTasks_shouldShowAllTasks() throws IOException {
        manager.addTask("task A");
        manager.addTask("task B");
        outContent.reset();
        manager.listTasks(null);
        String output = outContent.toString();
        assertTrue(output.contains("[1]"));
        assertTrue(output.contains("[2]"));
        assertTrue(output.contains("task A"));
        assertTrue(output.contains("task B"));
    }

    @Test
    void listTasks_shouldShowNoTasksMessage() throws IOException {
        manager.listTasks(null);
        assertTrue(outContent.toString().contains("No tasks found"));
    }

    @Test
    void listTasks_withFilter_shouldOnlyShowMatching() throws IOException {
        manager.addTask("todo task");
        manager.markTask(1, "done");
        manager.addTask("another todo");
        outContent.reset();

        manager.listTasks("todo");
        String output = outContent.toString();
        assertTrue(output.contains("[2]"));
        assertTrue(output.contains("another todo"));
        assertFalse(output.contains("[1]"));
    }

    @Test
    void addTask_shouldAutoIncrementId() throws IOException {
        manager.addTask("first");
        manager.addTask("second");
        manager.addTask("third");
        outContent.reset();
        manager.listTasks(null);
        String output = outContent.toString();
        assertTrue(output.contains("[1]"));
        assertTrue(output.contains("[2]"));
        assertTrue(output.contains("[3]"));
    }
}
