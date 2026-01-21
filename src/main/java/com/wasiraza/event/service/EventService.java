package com.wasiraza.event.service;

import java.time.Instant;
import java.util.UUID;
import java.util.function.Supplier;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.wasiraza.event.api.EventRequest;
import com.wasiraza.event.api.EventResponse;
import com.wasiraza.event.domain.EventEntity;
import com.wasiraza.event.repository.EventRepository;
import com.wasiraza.event.util.JsonUtils;


@Service
public class EventService {

    private final EventRepository repository;
    public EventService(EventRepository repository) {
        this.repository = repository;
    }


    // ✅ CREATE EVENT
    public EventResponse create(String idempotencyKey, EventRequest request) {

        // Idempotency check
        return repository.findByIdempotencyKey(idempotencyKey)
                .map(existing
                        -> new EventResponse(existing.getEventId())
                )
                .orElseGet(new Supplier<EventResponse>() {
            @Override
            public EventResponse get() {
                EventEntity event = new EventEntity();
                event.setEventId(UUID.randomUUID());
                event.setSource(request.getSource());
                event.setEventType(request.getEventType());
                event.setPayload(JsonUtils.toJson(request.getPayload()));
                event.setIdempotencyKey(idempotencyKey);
                event.setCreatedAt(Instant.now());
                
                repository.save(event);
                
                return new EventResponse(event.getEventId());
            }
        });
    }

    // ✅ LIST EVENTS
    public Page<EventEntity> getEvents(int page, int size) {
        return repository.findAllByOrderByCreatedAtDesc(
                PageRequest.of(page, size)
        );
    }
}
