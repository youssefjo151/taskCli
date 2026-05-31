package com.tasktracker;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        if (args.length == 0) {
            printHelp();
            return;
        }

        JsonFileHandler.initFile();
        TaskManager manager = new TaskManager();
        String command = args[0];

        switch (command) {
            case "add":
                if (args.length < 2) { System.out.println("Usage: add <description>"); return; }
                manager.addTask(args[1]);
                break;
            case "update":
                if (args.length < 3) { System.out.println("Usage: update <id> <description>"); return; }
                manager.updateTask(Integer.parseInt(args[1]), args[2]);
                break;
            case "delete":
                if (args.length < 2) { System.out.println("Usage: delete <id>"); return; }
                manager.deleteTask(Integer.parseInt(args[1]));
                break;
            case "mark-in-progress":
                if (args.length < 2) { System.out.println("Usage: mark-in-progress <id>"); return; }
                manager.markTask(Integer.parseInt(args[1]), "in-progress");
                break;
            case "mark-done":
                if (args.length < 2) { System.out.println("Usage: mark-done <id>"); return; }
                manager.markTask(Integer.parseInt(args[1]), "done");
                break;
            case "list":
                if (args.length == 1) manager.listTasks(null);
                else if (args[1].equals("done")) manager.listTasks("done");
                else if (args[1].equals("todo")) manager.listTasks("todo");
                else if (args[1].equals("in-progress")) manager.listTasks("in-progress");
                else System.out.println("Unknown filter: " + args[1]);
                break;
            default:
                printHelp();
        }
    }

    private static void printHelp() {
        System.out.println("Commands:");
        System.out.println("  add <description>");
        System.out.println("  update <id> <description>");
        System.out.println("  delete <id>");
        System.out.println("  mark-in-progress <id>");
        System.out.println("  mark-done <id>");
        System.out.println("  list");
        System.out.println("  list done");
        System.out.println("  list todo");
        System.out.println("  list in-progress");
    }
}