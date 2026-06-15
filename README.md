# Event Ingestion Platform
It’s a backend service that safely receives events from clients, validates them, prevents duplicates, and stores flexible event data reliably in a database.

A production-oriented **event ingestion API** built with Spring Boot and PostgreSQL, designed to safely ingest events with **idempotent writes**, **schema versioning**, and **flexible JSON payloads**.

This project focuses on real-world backend engineering concerns: correctness, reliability, and maintainability.

---

## Features

- REST API for ingesting events
- Idempotent writes using an `Idempotency-Key` header
- Flexible event payloads stored as PostgreSQL `jsonb`
- PostgreSQL running in Docker
- Schema migrations managed with Liquibase
- Request validation and centralized error handling
- Request timing logs for performance visibility
- Health checks via Spring Boot Actuator
- Paginated event retrieval

---

## Design Highlights

### Idempotency
To support safe retries, each POST request requires an `Idempotency-Key`.

- Duplicate requests return the same event ID
- No duplicate rows are created
- Mirrors behavior used by APIs like Stripe and AWS

---

### JSONB Payload Storage
Event payloads are stored as `jsonb` to support flexible schemas.

- API accepts payloads as `Map<String, Object>`
- Payloads are serialized to JSON before persistence
- Database enforces JSON validity
- Avoids complex ORM custom types

---

### Schema Management
Liquibase manages database schema evolution.

- Repeatable migrations
- Clear schema history
- Hibernate is used for ORM, not schema ownership

---

## Architecture

```bash
Controller → Service → Repository → PostgreSQL
|
└── Idempotency logic
```

## API Usage

### Create Event

```bash
curl -i -X POST http://localhost:8080/events \
  -H "Content-Type: application/json" \
  -H "Idempotency-Key: example-123" \
  -d '{
    "source": "web",
    "eventType": "click",
    "payload": { "x": 10, "y": 20 }
  }'
```
### Response 
 ```bash
 { "eventId": "91b1ff77-a0b3-4382-abf5-428bbb2f871d" }
```

### List Events
```bash
curl http://localhost:8080/events?page=0&size=10
```

### Health Check
```bash
curl http://localhost:8080/actuator/health
```


## Tech Stack

- Java 17

- Spring Boot

- Spring Web / Spring Data JPA

- PostgreSQL (JSONB)

- Liquibase

- Docker / Docker Compose

- Maven

## Future Improvements

- Async ingestion

- Dead-letter queue

- Kafka-based pipelines

- Metrics dashboards

- Rate limiting
