package com.example.OnlineFoodOrderingSystem.service;


import com.example.OnlineFoodOrderingSystem.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    User register(User user);                 // create user (register)
    Optional<User> findByEmail(String email); // find by email (auth)
    User getById(Long id);
    List<User> getAll();
    User update(Long id, User user);
    void delete(Long id);
}
