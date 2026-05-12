package com.example.tp_web_dynamique.security;

import com.example.tp_web_dynamique.shop.model.AppUser;
import com.example.tp_web_dynamique.shop.model.Product;
import com.example.tp_web_dynamique.shop.model.Role;
import com.example.tp_web_dynamique.shop.repository.AppUserRepository;
import com.example.tp_web_dynamique.shop.repository.ProductRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AppUserRepository userRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(AppUserRepository userRepository,
                           ProductRepository productRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.findByUsername("admin").isEmpty()) {
            AppUser admin = new AppUser();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ROLE_ADMIN);
            userRepository.save(admin);
        }

        if (userRepository.findByUsername("user").isEmpty()) {
            AppUser user = new AppUser();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setRole(Role.ROLE_USER);
            userRepository.save(user);
        }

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