package com.fleep.taskmanager.dto;

import com.fleep.taskmanager.model.Priority;
import jakarta.validation.constraints.NotNull;

public class UpdatePriorityRequest {
    @NotNull
    private Priority priority;
    public Priority getPriority() {
        return priority;
    }
}
