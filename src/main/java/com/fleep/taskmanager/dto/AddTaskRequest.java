package com.fleep.taskmanager.dto;

import com.fleep.taskmanager.model.Priority;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class AddTaskRequest {
    @NotBlank
    private String title;
    @FutureOrPresent
    private LocalDate dueDate;
    @NotNull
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
