package com.example.democlient.controller;

import com.example.democlient.service.HealthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping
public class HealthController {
    @Autowired
    private HealthService healthService;

    @GetMapping("/health")
    public Mono<Map<String, Object>> health() {
        return healthService.getHealth();
    }
}
