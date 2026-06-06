package com.example.eventGatewayService.controller;


import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/health")
    public Map<String,Object> health() {

        return Map.of(
                "service","event-gateway",
                "status","UP"
        );
    }
}
