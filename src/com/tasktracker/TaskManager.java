package com.tasktracker;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class TaskManager {

    public void addTask(String description) throws IOException {
        List<Task> tasks = JsonFileHandler.loadTasks();
        int newId = tasks.isEmpty() ? 1 : tasks.get(tasks.size() - 1).getId() + 1;
        Task task = new Task(newId, description);
        tasks.add(task);
        JsonFileHandler.saveTasks(tasks);
        System.out.println("Task added successfully (ID: " + newId + ")");
    }

    public void updateTask(int id, String newDescription) throws IOException {
        List<Task> tasks = JsonFileHandler.loadTasks();
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setDescription(newDescription);
                task.setUpdatedAt(LocalDateTime.now());
                JsonFileHandler.saveTasks(tasks);
                System.out.println("Task updated successfully");
                return;
            }
        }
        System.out.println("Task not found");
    }

    public void deleteTask(int id) throws IOException {
        List<Task> tasks = JsonFileHandler.loadTasks();
        boolean removed = tasks.removeIf(t -> t.getId() == id);
        if (removed) {
            JsonFileHandler.saveTasks(tasks);
            System.out.println("Task deleted successfully");
        } else {
            System.out.println("Task not found");
        }
    }

    public void markTask(int id, String status) throws IOException {
        List<Task> tasks = JsonFileHandler.loadTasks();
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setStatus(status);
                task.setUpdatedAt(LocalDateTime.now());
                JsonFileHandler.saveTasks(tasks);
                System.out.println("Task marked as " + status);
                return;
            }
        }
        System.out.println("Task not found");
    }

    public void listTasks(String filter) throws IOException {
        List<Task> tasks = JsonFileHandler.loadTasks();
        List<Task> filtered;

        if (filter == null) {
            filtered = tasks;
        } else {
            filtered = tasks.stream()
                .filter(t -> t.getStatus().equals(filter))
                .collect(Collectors.toList());
        }

        if (filtered.isEmpty()) {
            System.out.println("No tasks found");
            return;
        }

        for (Task task : filtered) {
            System.out.println("[" + task.getId() + "] " + task.getDescription() + " - " + task.getStatus() + " (created: " + task.getCreatedAt() + ")");
        }
    }
}