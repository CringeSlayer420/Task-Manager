package com.fleep.taskmanager.exception;

public class TaskNotFoundException extends RuntimeException {
        private final int taskId;

        public TaskNotFoundException(int taskId) {
            super("Task with id " + taskId + " not found.");
            this.taskId = taskId;
        }

        public int getTaskId() {
            return taskId;
        }
}
