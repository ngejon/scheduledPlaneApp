package com.jon.scheduledplaneapp.service;

import com.jon.scheduledplaneapp.client.SchedulerClient;
import com.jon.scheduledplaneapp.dto.CreateJobRequest;
import org.springframework.stereotype.Service;

@Service
public class SchedulerService {

    private final SchedulerClient schedulerClient;

    public SchedulerService(SchedulerClient schedulerClient) {
        this.schedulerClient = schedulerClient;
    }

    public String createJob(CreateJobRequest req) {
        System.out.println("Service received job: " + req.getJobName());

        String schedulerResponse = schedulerClient.createJob(req);

        return "Scheduler response: " + schedulerResponse;
    }
}