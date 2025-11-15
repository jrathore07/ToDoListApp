package com.todolist;

import java.util.Scanner;

public class ConsoleUI {

    private TaskManager manager = new TaskManager();
    private Scanner sc = new Scanner(System.in);

    // COLORS
    private final String RESET = "\u001B[0m";
    private final String CYAN = "\u001B[36m";
    private final String GREEN = "\u001B[32m";
    private final String YELLOW = "\u001B[33m";
    private final String RED = "\u001B[31m";
    private final String PURPLE = "\u001B[35m";

    public void start() {

        while (true) {
            System.out.println(PURPLE + "\n=============================");
            System.out.println("      TO-DO LIST APP");
            System.out.println("=============================" + RESET);

            System.out.println(CYAN + "1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit" + RESET);

            System.out.print(YELLOW + "\nEnter your choice: " + RESET);
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addTask();
                case 2 -> viewTasks();
                case 3 -> completeTask();
                case 4 -> deleteTask();
                case 5 -> {
                    System.out.println(GREEN + "Goodbye! 👋" + RESET);
                    return;
                }
                default -> System.out.println(RED + "Invalid choice!" + RESET);
            }
        }
    }

    private void addTask() {
        System.out.print("\nEnter task title: ");
        String title = sc.nextLine();
        manager.addTask(title);
        System.out.println(GREEN + "Task added successfully!" + RESET);
    }

    private void viewTasks() {
        System.out.println("\n" + CYAN + "Your Tasks:" + RESET);
        for (Task t : manager.getTasks()) {
            System.out.println(YELLOW + t + RESET);
        }
    }

    private void completeTask() {
        System.out.print("\nEnter task ID to mark completed: ");
        int id = sc.nextInt();

        manager.completeTask(id);
        System.out.println(GREEN + "Task marked as completed!" + RESET);
    }

    private void deleteTask() {
        System.out.print("\nEnter task ID to delete: ");
        int id = sc.nextInt();

        manager.deleteTask(id);
        System.out.println(RED + "Task deleted!" + RESET);
    }
}
