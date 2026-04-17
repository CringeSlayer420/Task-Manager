package com.fleep.taskmanager.dto;

import java.time.LocalDate;

public class UpdateDueDateRequest {
    private LocalDate dueDate;
    public LocalDate getDueDate() {
        return dueDate;
    }
}
