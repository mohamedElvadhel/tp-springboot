package com.example.tp_web_dynamique.shop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tp_web_dynamique.shop.model.AppUser;
import com.example.tp_web_dynamique.shop.model.Order;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomer(AppUser customer);
}