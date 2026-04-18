package com.fleep.taskmanager.service;

import com.fleep.taskmanager.exception.TaskNotFoundException;
import com.fleep.taskmanager.model.Priority;
import com.fleep.taskmanager.model.Task;
import com.fleep.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service

public class TaskManager {
    private final TaskRepository taskRepository;

    public TaskManager(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task addTask(String title, LocalDate dueDate, Priority priority) {
        Task task = new Task(title, dueDate, priority, false);
        taskRepository.save(task);
        return task;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();

    }

    public void removeTask(int taskId) {
        if (taskRepository.existsById(taskId)) {
            taskRepository.deleteById(taskId);
        } else {
            throw new TaskNotFoundException(taskId);
        }
    }

    public Task toggleCompleted(int taskId) {
        Optional<Task> optional = taskRepository.findById(taskId);
        if (optional.isPresent()) {
            Task task = optional.get();
            task.setCompleted(!task.isCompleted());
            taskRepository.save(task);
            return task;
        } else {
            throw new TaskNotFoundException(taskId);
        }
    }

    public Task updateTitle(int taskId, String title) {
        Optional<Task> optional = taskRepository.findById(taskId);
        if(optional.isPresent()) {
            Task task = optional.get();
            task.setTitle(title);
            taskRepository.save(task);
            return task;
        } else {
            throw new TaskNotFoundException(taskId);
        }
    }


    public Task updateDueDate(int taskId, LocalDate dueDate) {
        Optional<Task> optional = taskRepository.findById(taskId);
        if(optional.isPresent()) {
            Task task = optional.get();
            task.setDueDate(dueDate);
            taskRepository.save(task);
            return task;
        } else {
            throw new TaskNotFoundException(taskId);
        }
    }

    public Task updatePriority(int taskId, Priority priority) {
        Optional<Task> optional = taskRepository.findById(taskId);
        if(optional.isPresent()) {
            Task task = optional.get();
            task.setPriority(priority);
            taskRepository.save(task);
            return task;
        } else {
            throw new TaskNotFoundException(taskId);
        }
    }
}
