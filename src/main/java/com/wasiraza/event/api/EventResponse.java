package com.wasiraza.event.api;

import java.util.UUID;

public class EventResponse {

    private UUID eventId;

    public EventResponse(UUID eventId) {
        this.eventId = eventId;
    }

    public UUID getEventId() {
        return eventId;
    }
}
