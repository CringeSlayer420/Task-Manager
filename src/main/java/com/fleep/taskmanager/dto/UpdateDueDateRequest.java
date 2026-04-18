    package com.fleep.taskmanager.dto;

    import jakarta.validation.constraints.Future;

    import java.time.LocalDate;

    public class UpdateDueDateRequest {
        @Future
        private LocalDate dueDate;
        public LocalDate getDueDate() {
            return dueDate;
        }
    }
