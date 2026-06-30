package com.github.hienlamdev.subject1.controllers;

import com.github.hienlamdev.subject1.models.User;
import com.github.hienlamdev.subject1.repositories.UserRepository;
import com.github.hienlamdev.subject1.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping
    public List<User> getAll(){
        return userService.findALlUsers();
    }
}
