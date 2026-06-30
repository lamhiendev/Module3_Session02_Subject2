package com.github.hienlamdev.subject1.controllers;

import com.github.hienlamdev.subject1.models.Task;
import com.github.hienlamdev.subject1.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    @Autowired
    private TaskService taskService;
    @GetMapping
    public List<Task> getAll(){
        return taskService.findAllTasks();
    }
}
