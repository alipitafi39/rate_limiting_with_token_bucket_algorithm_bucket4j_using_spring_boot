package com.implement.rate_limiting.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RateLimitingController {

    @GetMapping("/api/test")
    public String test() {
        return "Request successful!";
    }

    @GetMapping("/api/hello")
    public String hello() {
        return "Hello, Rate Limiting!";
    }
}