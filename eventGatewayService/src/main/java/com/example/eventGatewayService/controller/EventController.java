package com.example.eventGatewayService.controller;


import com.example.eventGatewayService.dto.EventRequest;
import com.example.eventGatewayService.service.EventService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> create(
            @Valid
            @RequestBody EventRequest request)
            throws Exception {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.create(request));
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<?> get(
            @PathVariable String eventId) {

        return ResponseEntity.ok(
                service.getByEventId(eventId)
        );
    }

    @GetMapping
    public ResponseEntity<?> byAccount(
            @RequestParam String account) {

        return ResponseEntity.ok(
                service.getByAccount(account)
        );
    }
}