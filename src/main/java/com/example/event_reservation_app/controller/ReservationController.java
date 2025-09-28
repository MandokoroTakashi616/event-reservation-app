package com.example.event_reservation_app.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.event_reservation_app.dto.AdminReservationSummary;
import com.example.event_reservation_app.dto.UserReservationSummary;
import com.example.event_reservation_app.entity.Reservation;
import com.example.event_reservation_app.repository.ReservationRepository;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationRepository reservationRepository;

    public ReservationController(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    // --------------------------------------
    // 予約作成
    // POST /reservations
    // --------------------------------------
    @PostMapping
    public Reservation createReservation(@RequestBody Reservation reservation) {
        reservation.setCreatedAt(LocalDateTime.now());
        return reservationRepository.save(reservation);
    }

    // --------------------------------------
    // ユーザーごとの予約一覧
    // GET /reservations?userId={id}
    // --------------------------------------
    @GetMapping
    public List<UserReservationSummary> getReservationsByUser(@RequestParam Integer userId) {
        return reservationRepository.findUserReservationSummaries(userId);
    }

    // --------------------------------------
    // 全予約一覧（管理者向け）
    // GET /reservations/all
    // 将来的にSpring SecurityでROLE_ADMINに限定することを想定
    // --------------------------------------
    @GetMapping("/all")
    public List<AdminReservationSummary> getAllReservations() {
        return reservationRepository.findAdminReservationSummaries();
    }

    // --------------------------------------
    // 予約キャンセル
    // DELETE /reservations/{id}
    // --------------------------------------
    @DeleteMapping("/{id}")
    public void deleteReservation(@PathVariable Integer id) {
        reservationRepository.deleteById(id);
    }
}
