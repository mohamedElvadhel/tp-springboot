package com.example.tp_web_dynamique.shop.service;

import com.example.tp_web_dynamique.shop.model.*;
import com.example.tp_web_dynamique.shop.repository.AppUserRepository;
import com.example.tp_web_dynamique.shop.repository.OrderRepository;
import com.example.tp_web_dynamique.shop.repository.ProductRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.Principal;
import java.util.Collections;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final AppUserRepository userRepository;

    public OrderService(OrderRepository orderRepository,
                        ProductRepository productRepository,
                        AppUserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Order buyProduct(Long productId, Integer quantity, Principal principal) {
        AppUser customer = userRepository.findByUsername(principal.getName()).orElseThrow();
        Product product = productRepository.findById(productId).orElseThrow();

        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("Invalid quantity");
        }

        if (product.getStock() == null || product.getStock() < quantity) {
            throw new IllegalStateException("Not enough stock");
        }

        product.setStock(product.getStock() - quantity);
        productRepository.save(product);

        Order order = new Order();
        order.setCustomer(customer);

        OrderItem item = new OrderItem();
        item.setProduct(product);
        item.setQuantity(quantity);
        item.setUnitPrice(product.getPrice());
        item.setOrder(order);

        order.setItems(Collections.singletonList(item));
        return orderRepository.save(order);
    }

    public List<Order> getMyOrders(Principal principal) {
        AppUser customer = userRepository.findByUsername(principal.getName()).orElseThrow();
        return orderRepository.findByCustomer(customer);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}