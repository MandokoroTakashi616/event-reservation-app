package com.example.event_reservation_app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.event_reservation_app.dto.AdminReservationSummary;
import com.example.event_reservation_app.dto.UserReservationSummary;
import com.example.event_reservation_app.entity.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Integer> {
    List<Reservation> findByUserId(Integer userId);

    // ユーザー向け: イベント名とイベント日を取得
    @Query(value = "SELECT e.title AS eventTitle, e.date AS eventDate \n" +
                   "FROM reservations r \n" +
                   "JOIN events e ON e.id = r.event_id \n" +
                   "WHERE r.user_id = :userId",
           nativeQuery = true)
    List<UserReservationSummary> findUserReservationSummaries(@Param("userId") Integer userId);

    // 管理者向け: ユーザー名とイベント名を取得
    @Query(value = "SELECT u.name AS userName, e.title AS eventTitle \n" +
                   "FROM reservations r \n" +
                   "JOIN users u ON u.id = r.user_id \n" +
                   "JOIN events e ON e.id = r.event_id",
           nativeQuery = true)
    List<AdminReservationSummary> findAdminReservationSummaries();
}
