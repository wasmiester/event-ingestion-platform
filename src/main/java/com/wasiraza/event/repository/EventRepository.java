package com.wasiraza.event.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.wasiraza.event.domain.EventEntity;

public interface EventRepository extends JpaRepository<EventEntity, UUID> {

    Optional<EventEntity> findByIdempotencyKey(String idempotencyKey);

    Page<EventEntity> findAllByOrderByCreatedAtDesc(Pageable pageable);
}