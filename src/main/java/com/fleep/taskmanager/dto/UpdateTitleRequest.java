package com.fleep.taskmanager.dto;

import jakarta.validation.constraints.NotBlank;

public class UpdateTitleRequest {
    @NotBlank
    private String title;
    public String getTitle() {
        return title;
    }
}
