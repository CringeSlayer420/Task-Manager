package com.fleep.taskmanager.dto;

import com.fleep.taskmanager.model.Priority;
import jakarta.validation.constraints.FutureOrPresent;

import java.time.LocalDate;

public class UpdateTaskRequest {
    private String title;
    @FutureOrPresent
    private LocalDate dueDate;
    private Priority priority;

    public String getTitle() {
        return title;
    }
    public LocalDate getDueDate() {
        return dueDate;
    }
    public Priority getPriority() {
        return priority;
    }
}
