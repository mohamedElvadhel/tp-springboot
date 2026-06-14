package com.example.tp_web_dynamique.shop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tp_web_dynamique.shop.model.AppUser;

import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByUsername(String username);
}