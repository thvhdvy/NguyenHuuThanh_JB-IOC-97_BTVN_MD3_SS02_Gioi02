package com.example.taskmanagement.controllers;


import com.example.taskmanagement.models.Task;
import com.example.taskmanagement.repositories.TaskRepository;
import com.example.taskmanagement.repositories.UserRepository;
import com.example.taskmanagement.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(@RequestParam(required = false) String title) {
        List<Task> tasks = this.taskService.findAllTasks();

        if (title != null && !title.isBlank()) {
            tasks = tasks.stream()
                    .filter(t -> t.getTitle().toLowerCase().contains(title.toLowerCase()))
                    .toList();
        }
        return new ResponseEntity<>(tasks, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody Task newTask) {

        boolean result = this.taskService.createTask(newTask);
        if(!result) {
            return new ResponseEntity<>("User khong ton tai",HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(newTask, HttpStatus.CREATED);
    }

}
