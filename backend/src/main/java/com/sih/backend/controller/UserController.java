package com.sih.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sih.backend.model.User;
import com.sih.backend.service.UserService;
//updated
@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    @Autowired
    private UserService service;
    @GetMapping("/test")
    public String test() {
        return "Backend is running successfully!";
    }
    // Register API
    @PostMapping("/register")
    public User register(@RequestBody User user) {	
        return service.register(user);
    }

    // Login API
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {

        User loggedUser = service.login(
                user.getEmail(),
                user.getPassword(),
                user.getStudentId(),
                user.getCollege()
        );

        if (loggedUser != null) {
            return ResponseEntity.ok(loggedUser);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid credentials");
        }
    }
}