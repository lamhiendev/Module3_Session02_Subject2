package com.github.hienlamdev.subject1.services;

import com.github.hienlamdev.subject1.models.Task;
import com.github.hienlamdev.subject1.repositories.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;
    public List<Task> findAllTasks(){
        return taskRepository.findAll();
    }
}
