package com.tasktracker;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;

class JsonFileHandlerTest {

    @TempDir
    Path tempDir;

    private String originalFilePath;

    @BeforeEach
    void setUp() {
        originalFilePath = tempDir.resolve("tasks.json").toString();
        JsonFileHandler.setTestFilePath(originalFilePath);
    }

    @AfterEach
    void tearDown() {
        JsonFileHandler.setTestFilePath("tasks.json");
    }

    @Test
    void initFile_shouldCreateEmptyJsonArray() throws IOException {
        JsonFileHandler.initFile();
        assertTrue(Files.exists(Paths.get(originalFilePath)));
        String content = Files.readString(Paths.get(originalFilePath));
        assertEquals("[]", content);
    }

    @Test
    void initFile_shouldNotOverwriteExistingFile() throws IOException {
        Files.writeString(Paths.get(originalFilePath), "existing");
        JsonFileHandler.initFile();
        String content = Files.readString(Paths.get(originalFilePath));
        assertEquals("existing", content);
    }

    @Test
    void saveAndLoad_roundtrip() throws IOException {
        Task t1 = new Task(1, "buy milk");
        Task t2 = new Task(2, "write code");
        t2.setStatus("in-progress");
        JsonFileHandler.saveTasks(List.of(t1, t2));

        List<Task> loaded = JsonFileHandler.loadTasks();
        assertEquals(2, loaded.size());
        assertEquals(1, loaded.get(0).getId());
        assertEquals("buy milk", loaded.get(0).getDescription());
        assertEquals("todo", loaded.get(0).getStatus());
        assertEquals(2, loaded.get(1).getId());
        assertEquals("write code", loaded.get(1).getDescription());
        assertEquals("in-progress", loaded.get(1).getStatus());
    }

    @Test
    void loadTasks_shouldReturnEmptyListForEmptyFile() throws IOException {
        Files.writeString(Paths.get(originalFilePath), "[]");
        List<Task> tasks = JsonFileHandler.loadTasks();
        assertTrue(tasks.isEmpty());
    }

    @Test
    void loadTasks_shouldThrowWhenFileMissing() {
        assertThrows(IOException.class, JsonFileHandler::loadTasks);
    }

    @Test
    void saveTasks_shouldOverwriteFileContent() throws IOException {
        JsonFileHandler.saveTasks(List.of(new Task(1, "first")));
        JsonFileHandler.saveTasks(List.of(new Task(2, "second")));
        List<Task> loaded = JsonFileHandler.loadTasks();
        assertEquals(1, loaded.size());
        assertEquals(2, loaded.get(0).getId());
    }
}
