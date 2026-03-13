package com.jon.scheduledplaneapp.controller;

import com.jon.scheduledplaneapp.dto.CreateJobRequest;
import com.jon.scheduledplaneapp.service.SchedulerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/scheduler")
public class SchedulerController {

    private final SchedulerService schedulerService;

    public SchedulerController(SchedulerService schedulerService) {
        this.schedulerService = schedulerService;
    }

    @PostMapping("/jobs")
    public String createJob(@RequestBody CreateJobRequest req) {
        return schedulerService.createJob(req);
    }
}