package com.tasktracker;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class JsonFileHandler {
	private static String FILE_PATH = "tasks.json";

	static void setTestFilePath(String path) {
		FILE_PATH = path;
	}
			
	public static void initFile()throws IOException {
		Path path = Paths.get(FILE_PATH);
		if(!Files.exists(path)) {
			Files.writeString(path, "[]");
		}
	}
	
	public static List<Task> loadTasks() throws IOException {
		String content = Files.readString(Paths.get(FILE_PATH));
		content = content.trim();
		List<Task> tasks = new ArrayList<>();
		
		if (content.equals("[]")  || content.isEmpty()) return tasks;
		
		content = content.substring(1, content.length() -1).trim();
		
		List<String> taskBlocks = splitTaskBlocks(content);
		
        for (String block : taskBlocks) {
        	Task task = parseTask(block.trim());
           if (task != null) tasks.add(task);
		}
		return tasks;
	}
	
	
    public static void saveTasks(List<Task> tasks) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        for (int i = 0; i < tasks.size(); i++) {
            sb.append(taskToJson(tasks.get(i)));
            if (i < tasks.size() - 1) sb.append(",");
            sb.append("\n");
        }
        sb.append("]");
        Files.writeString(Paths.get(FILE_PATH), sb.toString());
    }

    private static String taskToJson(Task task) {
        return String.format(
            "  {\"id\":%d,\"description\":\"%s\",\"status\":\"%s\",\"createdAt\":\"%s\",\"updatedAt\":\"%s\"}",
            task.getId(),
            task.getDescription(),
            task.getStatus(),
            task.getCreatedAt().toString(),
            task.getUpdatedAt().toString()
        );
    }
	
	
	
	
	//helper methods 
	   private static List<String> splitTaskBlocks(String content) {
	        List<String> blocks = new ArrayList<>();
	        int depth = 0;
	        int start = 0;
	        for (int i = 0; i < content.length(); i++) {
	            char c = content.charAt(i);
	            if (c == '{') { if (depth == 0) start = i; depth++; }
	            else if (c == '}') { depth--; if (depth == 0) blocks.add(content.substring(start, i + 1)); }
	        }
	        return blocks;
	    }
	   
	   private static Task parseTask(String block) {
	        try {
	            int id = Integer.parseInt(extractValue(block, "id"));
	            String description = extractValue(block, "description");
	            String status = extractValue(block, "status");
	            String createdAt = extractValue(block, "createdAt");
	            String updatedAt = extractValue(block, "updatedAt");

	            Task task = new Task(id, description);
	            task.setStatus(status);
	            task.setCreatedAt(LocalDateTime.parse(createdAt));
	            task.setUpdatedAt(LocalDateTime.parse(updatedAt));
	            return task;
	        } catch (Exception e) {
	            return null;
	        }
	    }

	   private static String extractValue(String json, String key) {
	        String search = "\"" + key + "\":";
	        int start = json.indexOf(search) + search.length();
	        boolean isString = json.charAt(start) == '"';
	        if (isString) {
	            start++;
	            int end = json.indexOf("\"", start);
	            return json.substring(start, end);
	        } else {
	            int end = json.indexOf(",", start);
	            if (end == -1) end = json.indexOf("}", start);
	            return json.substring(start, end).trim();
	        }
	   }

}
