package com.interview.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Confirms the server boots and routing works before you've written any
 * business logic. Hit this first after `mvn spring-boot:run` to sanity-check
 * your environment, exactly like /health in the Python version.
 */
@RestController
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok");
    }
}
