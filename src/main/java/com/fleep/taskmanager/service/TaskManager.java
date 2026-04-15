package com.fleep.taskmanager.service;

import com.fleep.taskmanager.model.Priority;
import com.fleep.taskmanager.model.Task;
import com.fleep.taskmanager.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service

public class TaskManager {
    @Autowired
    private TaskRepository taskRepository;

    public void addTask(String title, LocalDate dueDate, Priority priority) {
        Task task = new Task(title, dueDate, priority, false);
        taskRepository.save(task);
    }

    public void printAllTasks() {
        List<Task> allTasks=taskRepository.findAll();
        if (allTasks.isEmpty()) {
            System.out.println("No tasks available");
        } else {
            for (Task allTask : allTasks) {
                System.out.println(allTask);
            }
        }
    }

    public void removeTask(int taskId) {
        if (taskRepository.existsById(taskId)){
            taskRepository.deleteById(taskId);
            System.out.println("Task removed");
        } else {
            System.out.println("Task not found");
        }
    }

    public void toggleCompleted(int taskId){
        Optional<Task> optional = taskRepository.findById(taskId);
        if(optional.isPresent()){
            Task task = optional.get();
            task.setCompleted(!task.isCompleted());
            taskRepository.save(task);
        }
    }

    public void updateTitle(int taskId, String title){
        Optional<Task> optional = taskRepository.findById(taskId);
        if(optional.isPresent()){
            Task task = optional.get();
            task.setTitle(title);
            taskRepository.save(task);
        }
    }

    public void updateDueDate(int taskId, LocalDate dueDate) {
        Optional<Task> optional = taskRepository.findById(taskId);
        if (optional.isPresent()) {
            Task task = optional.get();
            task.setDueDate(dueDate);
            taskRepository.save(task);
        }
    }
    public void updatePriority(int taskId, Priority priority) {
        Optional<Task> optional = taskRepository.findById(taskId);
        if (optional.isPresent()) {
            Task task = optional.get();
            task.setPriority(priority);
            taskRepository.save(task);
        }
    }
}
