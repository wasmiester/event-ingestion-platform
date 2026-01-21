package com.wasiraza.event.api;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wasiraza.event.service.EventService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> ingestEvent(
            @RequestHeader(value = "Idempotency-Key", required = false) String idempotencyKey,
            @Valid @RequestBody EventRequest request

    ) {
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            return ResponseEntity
                    .badRequest()
                    .body(Map.of("error", "Missing Idempotency-Key header"));
        }
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.create(idempotencyKey, request));
    }

    // LIST EVENTS
    @GetMapping
    public ResponseEntity<?> listEvents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(service.getEvents(page, size));
    }
}
