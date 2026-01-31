package com.securitydemo.springsecuritydemo.controllers;

import com.securitydemo.springsecuritydemo.entities.User;
import com.securitydemo.springsecuritydemo.service.CustomUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private CustomUserService userService;

    @GetMapping("/list")
    public List<User> showUsers() {
        return userService.getAllUsers();
    }

}
