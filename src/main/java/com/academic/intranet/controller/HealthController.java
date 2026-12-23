package com.academic.intranet.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController

public class HealthController {

    @GetMapping("/api/health")
    public String returnStatus() {
        return ("API is running");
    }

}
