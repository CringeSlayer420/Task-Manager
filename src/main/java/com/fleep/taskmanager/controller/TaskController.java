package com.fleep.taskmanager.controller;

import com.fleep.taskmanager.dto.AddTaskRequest;
import com.fleep.taskmanager.dto.UpdateDueDateRequest;
import com.fleep.taskmanager.dto.UpdatePriorityRequest;
import com.fleep.taskmanager.dto.UpdateTitleRequest;
import com.fleep.taskmanager.model.Task;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.fleep.taskmanager.service.TaskManager;

import java.util.List;


@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskManager taskManager;

    public TaskController(TaskManager taskManager) {
        this.taskManager = taskManager;
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        List<Task> tasks = taskManager.getAllTasks();
        return ResponseEntity.ok(tasks);
    }

    @PostMapping
    public ResponseEntity<Task> addTask(@Valid @RequestBody AddTaskRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(taskManager.addTask(request.getTitle(), request.getDueDate(), request.getPriority()));
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> removeTask(@PathVariable int taskId) {
        taskManager.removeTask(taskId);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{taskId}/toggle")
    public ResponseEntity<Task> toggleCompleted(@PathVariable int taskId) {
        Task task = taskManager.toggleCompleted(taskId);
        return ResponseEntity.ok(task);
    }

    @PutMapping("/{taskId}/title")
    public ResponseEntity<Task> updateTitle(@PathVariable int taskId, @Valid @RequestBody UpdateTitleRequest request) {
        Task task = taskManager.updateTitle(taskId, request.getTitle());
        return ResponseEntity.ok(task);
    }

    @PutMapping("/{taskId}/due-date")
    public ResponseEntity<Task> updateDueDate(@PathVariable int taskId, @Valid @RequestBody UpdateDueDateRequest request) {
        Task task = taskManager.updateDueDate(taskId, request.getDueDate());
        return ResponseEntity.ok(task);
    }

    @PutMapping("/{taskId}/priority")
    public ResponseEntity<Task> updatePriority(@PathVariable int taskId, @Valid @RequestBody UpdatePriorityRequest request) {
        Task task = taskManager.updatePriority(taskId, request.getPriority());
        return ResponseEntity.ok(task);
    }
}