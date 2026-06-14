package com.example.tp_web_dynamique.security;

import com.example.tp_web_dynamique.shop.model.Product;
import com.example.tp_web_dynamique.shop.repository.ProductRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataInitializer(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        if (productRepository.count() == 0) {
            Product p1 = new Product();
            p1.setName("Laptop");
            p1.setDescription("Ordinateur portable");
            p1.setPrice(800.0);
            p1.setStock(5);
            productRepository.save(p1);

            Product p2 = new Product();
            p2.setName("Phone");
            p2.setDescription("Téléphone intelligent");
            p2.setPrice(300.0);
            p2.setStock(3);
            productRepository.save(p2);
        }
    }
}