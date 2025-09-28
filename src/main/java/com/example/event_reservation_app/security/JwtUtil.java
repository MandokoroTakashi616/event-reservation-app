package com.example.event_reservation_app.security;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import com.example.event_reservation_app.entity.User;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private final Key SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256); // キー生成
    private final long EXPIRATION = 1000 * 60 * 60 * 24; // 1日

    public String generateToken(User user) {
        return Jwts.builder()
                .setSubject(user.getEmail())
                .claim("id", user.getId())
                .claim("role", user.getRole().name())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(SECRET_KEY)  // Key オブジェクトを使用
                .compact();
    }
}
