package com.fleep.taskmanager.controller;

import com.fleep.taskmanager.model.Priority;
import com.fleep.taskmanager.model.Task;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.fleep.taskmanager.service.TaskManager;

import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskManager taskManager;

    public TaskController(TaskManager taskManager) {
        this.taskManager = taskManager;
    }

    @GetMapping()
    public ResponseEntity<List<Task>> getAllTasks() {
        List<Task> tasks = taskManager.getAllTasks();
        return ResponseEntity.ok(tasks);
    }

    @PostMapping
    public ResponseEntity<Task> addTask(@RequestBody Task task) {
        return ResponseEntity.status(HttpStatus.CREATED).body(taskManager.addTask(task.getTitle(), task.getDueDate(), task.getPriority()));
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> removeTask(@PathVariable int taskId) {
        boolean removed = taskManager.removeTask(taskId);
        if (removed) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{taskId}/toggle")
    public ResponseEntity<Boolean> toggleCompleted(@PathVariable int taskId) {
        boolean updatedToggle = taskManager.toggleCompleted(taskId);
        if (updatedToggle) {
            return ResponseEntity.ok(updatedToggle);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @PutMapping("/{taskId}/title")
    public ResponseEntity<Boolean> updateTitle(@PathVariable int taskId, @RequestBody String title) {
        boolean updatedTitle = taskManager.updateTitle(taskId, title);
        if(updatedTitle){
            return ResponseEntity.ok(updatedTitle);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @PutMapping("/{taskId}/due-date")
    public ResponseEntity<Boolean> updateDueDate(@PathVariable int taskId, @RequestBody LocalDate dueDate) {
        boolean updatedDueDate = taskManager.updateDueDate(taskId, dueDate);
        if(updatedDueDate){
            return ResponseEntity.ok(updatedDueDate);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @PutMapping("/{taskId}/priority")
    public ResponseEntity<Boolean> updatePriority(@PathVariable int taskId, @RequestBody Priority priority) {
        boolean updatedPriority = taskManager.updatePriority(taskId, priority);
        if(updatedPriority){
            return ResponseEntity.ok(updatedPriority);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

