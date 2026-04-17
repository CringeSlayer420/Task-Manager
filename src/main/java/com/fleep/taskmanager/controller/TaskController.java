package com.fleep.taskmanager.controller;

import com.fleep.taskmanager.dto.AddTaskRequest;
import com.fleep.taskmanager.dto.UpdateDueDateRequest;
import com.fleep.taskmanager.dto.UpdatePriorityRequest;
import com.fleep.taskmanager.dto.UpdateTitleRequest;
import com.fleep.taskmanager.model.Task;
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
    public ResponseEntity<Task> addTask(@RequestBody AddTaskRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(taskManager.addTask(request.getTitle(), request.getDueDate(), request.getPriority()));
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> removeTask(@PathVariable int taskId) {
        boolean removed = taskManager.removeTask(taskId);
        return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @PatchMapping("/{taskId}/toggle")
    public ResponseEntity<Boolean> toggleCompleted(@PathVariable int taskId) {
        boolean updated = taskManager.toggleCompleted(taskId);
        return updated ? ResponseEntity.ok(true) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{taskId}/title")
    public ResponseEntity<Boolean> updateTitle(@PathVariable int taskId, @RequestBody UpdateTitleRequest request) {
        boolean updated = taskManager.updateTitle(taskId, request.getTitle());
        return updated ? ResponseEntity.ok(true) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{taskId}/due-date")
    public ResponseEntity<Boolean> updateDueDate(@PathVariable int taskId, @RequestBody UpdateDueDateRequest request) {
        boolean updated = taskManager.updateDueDate(taskId, request.getDueDate());
        return updated ? ResponseEntity.ok(true) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{taskId}/priority")
    public ResponseEntity<Boolean> updatePriority(@PathVariable int taskId, @RequestBody UpdatePriorityRequest request) {
        boolean updated = taskManager.updatePriority(taskId, request.getPriority());
        return updated ? ResponseEntity.ok(true) : ResponseEntity.notFound().build();
    }
}
