package com.example.OnlineFoodOrderingSystem.repository;


import com.example.OnlineFoodOrderingSystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by email (for authentication)
    Optional<User> findByEmail(String email);

    // Existence check
    boolean existsByEmail(String email);
}
