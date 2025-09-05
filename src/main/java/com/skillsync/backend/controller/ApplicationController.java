package com.skillsync.backend.controller;


import com.skillsync.backend.model.Application;
import com.skillsync.backend.service.ApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService appService;

    public ApplicationController(ApplicationService appService) {
        this.appService = appService;
    }

    @PostMapping("/apply")
    public ResponseEntity<Application> applyToJob(@RequestParam Long userId, @RequestParam Long jobId) {
        return ResponseEntity.ok(appService.applyToJob(userId, jobId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Application>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(appService.getApplicationsByUser(userId));
    }

    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<Application>> getByJob(@PathVariable Long jobId) {
        return ResponseEntity.ok(appService.getApplicationsByJob(jobId));
    }
}