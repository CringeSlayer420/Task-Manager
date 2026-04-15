package com.fleep.taskmanager.service;

import com.fleep.taskmanager.model.Priority;
import com.fleep.taskmanager.model.Task;
import com.fleep.taskmanager.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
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

    public List<Task> getAllTasks() {
        return taskRepository.findAll();

    }

    public boolean removeTask(int taskId) {
        if (taskRepository.existsById(taskId)){
            taskRepository.deleteById(taskId);
            return true;
        } else {
            return false;
        }
    }

    public boolean toggleCompleted(int taskId){
        Optional<Task> optional = taskRepository.findById(taskId);
        if(optional.isPresent()){
            Task task = optional.get();
            task.setCompleted(!task.isCompleted());
            taskRepository.save(task);
            return true;
        }
        else {
            return false;
        }
    }

    public boolean updateTitle(int taskId, String title){
        Optional<Task> optional = taskRepository.findById(taskId);
        if(optional.isPresent()){
            Task task = optional.get();
            task.setTitle(title);
            taskRepository.save(task);
            return true;
        }
        else{
            return false;
        }
    }

    public boolean updateDueDate(int taskId, LocalDate dueDate) {
        Optional<Task> optional = taskRepository.findById(taskId);
        if (optional.isPresent()) {
            Task task = optional.get();
            task.setDueDate(dueDate);
            taskRepository.save(task);
            return true;
        }
        else{
            return false;
        }
    }
    public boolean updatePriority(int taskId, Priority priority) {
        Optional<Task> optional = taskRepository.findById(taskId);
        if (optional.isPresent()) {
            Task task = optional.get();
            task.setPriority(priority);
            taskRepository.save(task);
            return true;
        }
        else{
            return false;
        }
    }
}
