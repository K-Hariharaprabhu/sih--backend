package com.sih.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sih.backend.model.Activity;
import com.sih.backend.service.ActivityService;

import java.util.List;

@RestController
@RequestMapping("/faculty")
@CrossOrigin
public class FacultyController {

    @Autowired
    private ActivityService service;

    // View pending activities
    @GetMapping("/pending")
    public List<Activity> pending() {
        return service.getPendingActivities();
    }

    // Verify activity
    @PutMapping("/faculty/verify/{activityId}/{userId}")
    public Activity verify(@PathVariable Long activityId,
                           @PathVariable Long userId) {
        return service.verify(activityId, userId);
    }
}