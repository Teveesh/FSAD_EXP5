package com.example.autowire.controller;

import com.example.autowire.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserController {
    @Autowired
    private UserService userService;

    public void createSampleUser() {
        userService.registerUser("bob", "bob@example.com");
    }
}
