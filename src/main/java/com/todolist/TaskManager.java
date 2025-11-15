package com.todolist;

import java.io.*;
import java.util.*;

public class TaskManager {

    private List<Task> tasks = new ArrayList<>();
    private final String FILE_NAME = "tasks.txt";

    public TaskManager() {
        loadTasks();
    }

    public void addTask(String title) {
        int id = tasks.size() + 1;
        tasks.add(new Task(id, title));
        saveTasks();
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void completeTask(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.setCompleted(true);
                saveTasks();
                return;
            }
        }
    }

    public void deleteTask(int id) {
        tasks.removeIf(t -> t.getId() == id);
        reassignIds();
        saveTasks();
    }

    private void reassignIds() {
        int count = 1;
        for (Task t : tasks) {
            try {
                var idField = Task.class.getDeclaredField("id");
                idField.setAccessible(true);
                idField.set(t, count++);
            } catch (Exception ignored) {}
        }
    }

    private void saveTasks() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Task t : tasks) {
                pw.println(t.getId() + "|" + t.getTitle() + "|" + t.isCompleted());
            }
        } catch (Exception ignored) {}
    }

    private void loadTasks() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String[] data = sc.nextLine().split("\\|");
                Task t = new Task(Integer.parseInt(data[0]), data[1]);
                t.setCompleted(Boolean.parseBoolean(data[2]));
                tasks.add(t);
            }
        } catch (Exception ignored) {}
    }
}
