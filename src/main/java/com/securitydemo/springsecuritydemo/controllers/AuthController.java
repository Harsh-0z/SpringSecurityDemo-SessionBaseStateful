package com.securitydemo.springsecuritydemo.controllers;


import com.securitydemo.springsecuritydemo.entities.User;
import com.securitydemo.springsecuritydemo.service.CustomUserService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final CustomUserService  customUserService;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public void register(@RequestBody User user, HttpServletResponse response) throws IOException {
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        customUserService.saveUser(user);
        log.info("User is registered successfully {}", user.getEmail());
        response.sendRedirect("/login");


    }



    @GetMapping("/profile")
    public String checkUser() {
        // Get the currently logged-in user
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        return "<h1>User Profile</h1>" +
                "<p><b>Email (Username):</b> " + auth.getName() + "</p>" +
                "<p><b>Roles:</b> " + auth.getAuthorities() + "</p>" +
                "<p><b>Status:</b> You are Authenticated!</p>" +
                "<br><a href='/logout'>Click here to Logout</a>";

        // "/logout" also handled by the spring security in the backend
    }



}
