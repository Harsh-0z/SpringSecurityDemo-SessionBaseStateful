package com.securitydemo.springsecuritydemo.controllers;


import com.securitydemo.springsecuritydemo.entities.User;
import com.securitydemo.springsecuritydemo.service.CustomUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {


    @Autowired
    private CustomUserService customUserService;



    @GetMapping("/users")
    public List<User> getUsers(){
        return customUserService.getAllUsers();
    }


    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id){
        customUserService.deleteUser(id);
        return "Deleted user with id: " + id;
    }
}
