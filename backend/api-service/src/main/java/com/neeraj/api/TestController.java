package com.neeraj.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class TestController {

    @GetMapping("/api/test")
    public Map<String, String> test() {
        return Map.of(
            "service", "api-service",
            "status", "running",
            "message", "Request successfully reached the backend API"
        );
    }
}