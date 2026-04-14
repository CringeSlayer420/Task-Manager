package com.fleep.taskmanager;

import java.time.LocalDate;
import java.util.ArrayList;

public class TaskManager {
    private int idCounter = 1;

    private final ArrayList<Task> allTasks = new ArrayList<>();

    public void addTask(String title, LocalDate dueDate, Priority priority) {
        Task task = new Task(title, dueDate, priority, false, idCounter);
        allTasks.add(task);
        idCounter++;
    }

    public void printAllTasks() {
        if (allTasks.isEmpty()) {
            System.out.println("No tasks available");
        } else {
            for (Task allTask : allTasks) {
                System.out.println(allTask);
            }
        }
    }

    public void removeTask(int taskId) {
        boolean removed = allTasks.removeIf(allTask -> allTask.getTaskId() == taskId);
        if (removed){
            System.out.println("Task removed");
        } else {
            System.out.println("Task not found");
        }
    }

    public void toggleCompleted(int taskId){
        for (Task currentTask : allTasks) {
            if (currentTask.getTaskId() == taskId) {
                currentTask.setCompleted(!currentTask.isCompleted());
                break;
            }
        }
    }
}
