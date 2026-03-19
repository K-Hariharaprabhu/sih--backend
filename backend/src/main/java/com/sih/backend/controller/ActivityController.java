package com.sih.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sih.backend.model.Activity;
import com.sih.backend.service.ActivityService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ActivityController {

    @Autowired
    private ActivityService service;

    // Upload activity (Student)
    @PostMapping("/student/activity/{userId}")
    public Activity upload(@RequestBody Activity activity,
                           @PathVariable Long userId) {
        return service.upload(activity, userId);
    }

    // Faculty verify
    @PutMapping("/faculty/verify/{activityId}/{userId}")
    public Activity verify(@PathVariable Long activityId,
                           @PathVariable Long userId) {
        return service.verify(activityId, userId);
    }

    // Admin approve
    @PutMapping("/admin/approve/{activityId}/{userId}")
    public Activity approve(@PathVariable Long activityId,
                            @PathVariable Long userId) {
        return service.approve(activityId, userId);
    }
}