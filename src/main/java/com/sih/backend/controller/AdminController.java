package com.sih.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sih.backend.model.Activity;
import com.sih.backend.service.ActivityService;

@RestController
@RequestMapping("/admin")
@CrossOrigin
public class AdminController {

    @Autowired
    private ActivityService service;

    // Approve activity
    @PutMapping("/approve/{activityId}/{userId}")
    public Activity approve(@PathVariable Long activityId,
                            @PathVariable Long userId) {
        return service.approve(activityId, userId);
    }
}