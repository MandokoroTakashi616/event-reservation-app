package com.example.event_reservation_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.event_reservation_app.entity.Event;

public interface EventRepository extends JpaRepository<Event, Integer> {
	
}
