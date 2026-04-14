package com.fleep.taskmanager;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        TaskManager taskManager = new TaskManager();

        taskManager.addTask("Buy groceries", LocalDate.of(2026, 4, 20), Priority.HIGH);
        taskManager.addTask("Clean room", LocalDate.of(2026, 4, 22), Priority.LOW);

        taskManager.printAllTasks();
    }
}
