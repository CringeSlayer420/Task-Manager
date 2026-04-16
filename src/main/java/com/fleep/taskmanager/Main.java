package com.fleep.taskmanager;

import com.fleep.taskmanager.model.Priority;
import com.fleep.taskmanager.service.TaskManager;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;

@SpringBootApplication
public class Main implements CommandLineRunner {
    private final TaskManager taskManager;

    public Main(TaskManager taskManager) {
        this.taskManager = taskManager;
    }

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);

    }

    @Override
    public void run(String @NonNull ... args) throws Exception {
        taskManager.addTask("Buy groceries", LocalDate.of(2026, 4, 29), Priority.HIGH);
        taskManager.addTask("Clean the house", LocalDate.of(2026, 4, 29), Priority.MEDIUM);
        taskManager.getAllTasks().forEach(System.out::println);
    }
}
