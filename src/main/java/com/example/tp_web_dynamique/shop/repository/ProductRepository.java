package com.example.tp_web_dynamique.shop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tp_web_dynamique.shop.model.Product;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByStockGreaterThan(Integer stock);
}