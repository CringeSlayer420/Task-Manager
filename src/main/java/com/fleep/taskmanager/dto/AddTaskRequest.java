package com.fleep.taskmanager.dto;

import com.fleep.taskmanager.model.Priority;

import java.time.LocalDate;

public class AddTaskRequest {
    private String title;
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
