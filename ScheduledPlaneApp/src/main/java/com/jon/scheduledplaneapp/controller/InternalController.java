package com.jon.scheduledplaneapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal")
public class InternalController {

    private int count1 = 0;
    private int count2 = 0;

    @PostMapping("/print1")
    public String printSomething1() {

        System.out.println("Job 1 is at: " + ++count1);

        return "Endpoint 1 executed";
    }

    @PostMapping("/print2")
    public String printSomething2() {

        System.out.println("Job 2 is at: " + ++count2);

        return "Endpoint 2 executed";
    }
}