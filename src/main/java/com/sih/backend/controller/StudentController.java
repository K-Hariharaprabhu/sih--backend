package com.sih.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sih.backend.model.Activity;
import com.sih.backend.service.ActivityService;

import java.util.List;

@RestController
@RequestMapping("/student")
@CrossOrigin
public class StudentController {

    @Autowired
    private ActivityService service;

    // Upload activity
    @PostMapping("/student/activity/{userId}")
    public Activity upload(@RequestBody Activity activity,
                           @PathVariable Long userId) {
        return service.upload(activity, userId);
    }

    // Get student activities
    @GetMapping("/activity/{id}")
    public List<Activity> get(@PathVariable Long id) {
        return service.getStudentActivities(id);
    }
}