package com.example.event_reservation_app.controller;

import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.event_reservation_app.entity.User;
import com.example.event_reservation_app.repository.UserRepository;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // --------------------------------------
    // ユーザー一覧取得（管理者用）
    // GET /users
    // --------------------------------------
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findByDeletedAtIsNull();
    }

    // --------------------------------------
    // ユーザー情報取得
    // GET /users/{id}
    // --------------------------------------
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Integer id) {
        return userRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    // --------------------------------------
    // ユーザー登録
    // POST /users
    // --------------------------------------
    @PostMapping
    public User createUser(@RequestBody User user) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        user.setPassword(encoder.encode(user.getPassword())); // ハッシュ化
        return userRepository.save(user);
    }

    // --------------------------------------
    // ユーザー情報更新（管理者 or 自分のみ）
    // PUT /users/{id}
    // --------------------------------------
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Integer id, @RequestBody User updatedUser) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        user.setName(updatedUser.getName());
        user.setEmail(updatedUser.getEmail());
        user.setPassword(encoder.encode(updatedUser.getPassword()));

        return userRepository.save(user);
    }

    // --------------------------------------
    // ユーザー削除（管理者用）
    // DELETE /users/{id}
    // --------------------------------------
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Integer id) {
        userRepository.softDeleteById(id);
    }
}
