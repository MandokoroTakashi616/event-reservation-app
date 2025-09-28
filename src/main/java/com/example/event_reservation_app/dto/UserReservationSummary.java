package com.example.event_reservation_app.dto;

import java.time.LocalDateTime;

public interface UserReservationSummary {
    String getEventTitle();
    LocalDateTime getEventDate();
}
