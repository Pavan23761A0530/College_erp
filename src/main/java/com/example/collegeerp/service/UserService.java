package com.example.collegeerp.service;

import java.util.Optional;

import com.example.collegeerp.entity.User;

public interface UserService {

    User registerUser(User user);

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

}