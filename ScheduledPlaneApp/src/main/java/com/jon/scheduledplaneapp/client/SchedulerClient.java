package com.jon.scheduledplaneapp.client;

import com.jon.scheduledplaneapp.dto.CreateJobRequest;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class SchedulerClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public String createJob(CreateJobRequest req) {
        String schedulerUrl = "http://localhost:8080/scheduler/job";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<CreateJobRequest> requestEntity = new HttpEntity<>(req, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(
                schedulerUrl,
                requestEntity,
                String.class
        );

        return response.getBody();
    }
}