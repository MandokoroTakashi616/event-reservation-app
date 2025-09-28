package com.example.event_reservation_app.repository;

import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.example.event_reservation_app.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
	
    Optional<User> findByIdAndDeletedAtIsNull(Integer id);
    
    List<User> findByDeletedAtIsNull();
    
    Optional<User> findByEmail(String email);
    
    @Modifying
    @Transactional
    @Query("UPDATE User u SET u.deletedAt = CURRENT_TIMESTAMP WHERE u.id = :id")
    void softDeleteById(Integer id);

}
