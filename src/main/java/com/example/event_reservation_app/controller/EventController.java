package com.example.event_reservation_app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.event_reservation_app.entity.Event;
import com.example.event_reservation_app.repository.EventRepository;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventRepository eventRepository;

    public EventController(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    // --------------------------------------
    // イベント一覧取得
    // GET /events
    // --------------------------------------
    @GetMapping
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    // --------------------------------------
    // イベント詳細取得
    // GET /events/{id}
    // --------------------------------------
    @GetMapping("/{id}")
    public Event getEventById(@PathVariable Integer id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + id));
    }

    // --------------------------------------
    // イベント作成（管理者用）
    // POST /events
    // --------------------------------------
    @PostMapping
    public Event createEvent(@RequestBody Event event) {
        return eventRepository.save(event);
    }

    // --------------------------------------
    // イベント更新（管理者用）
    // PUT /events/{id}
    // --------------------------------------
    @PutMapping("/{id}")
    public Event updateEvent(@PathVariable Integer id, @RequestBody Event updatedEvent) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + id));

        event.setTitle(updatedEvent.getTitle());
        event.setDescription(updatedEvent.getDescription());
        event.setDate(updatedEvent.getDate());
        event.setLocation(updatedEvent.getLocation());
        event.setCapacity(updatedEvent.getCapacity());
        event.setOrganizerId(updatedEvent.getOrganizerId());

        return eventRepository.save(event);
    }

    // --------------------------------------
    // イベント削除（管理者用）
    // DELETE /events/{id}
    // --------------------------------------
    @DeleteMapping("/{id}")
    public void deleteEvent(@PathVariable Integer id) {
        eventRepository.deleteById(id);
    }
}
