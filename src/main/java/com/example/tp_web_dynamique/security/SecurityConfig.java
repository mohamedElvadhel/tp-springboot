package com.example.tp_web_dynamique.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;

    public SecurityConfig(CustomUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .userDetailsService(userDetailsService)
            .authorizeHttpRequests(auth -> auth
                // Pages publiques
                .requestMatchers("/login", "/register", "/error", "/css/**", "/js/**", "/images/**").permitAll()

                // Blog - lecture publique
                .requestMatchers(HttpMethod.GET, "/articles", "/articles/{id}").permitAll()

                // Blog - commentaires ouverts, suppression par admin
                .requestMatchers(HttpMethod.POST, "/articles/*/comments").permitAll()
                .requestMatchers(HttpMethod.POST, "/articles/*/comments/delete/*").authenticated()

                // Blog - CRUD réservé à l'admin
                .requestMatchers(HttpMethod.POST, "/articles").hasRole("ADMIN")
                .requestMatchers("/articles/new").hasRole("ADMIN")
                .requestMatchers("/articles/edit/**").hasRole("ADMIN")
                .requestMatchers("/articles/update/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST, "/articles/delete/**").hasRole("ADMIN")

                // Shop - lecture publique
                .requestMatchers(HttpMethod.GET, "/products", "/products/**").permitAll()

                // Shop - achat pour les utilisateurs connectés
                .requestMatchers("/buy/**").hasAnyRole("USER", "ADMIN")
                .requestMatchers("/orders/my").hasAnyRole("USER", "ADMIN")
                .requestMatchers("/orders/all").hasRole("ADMIN")
                .requestMatchers("/admin/**").hasRole("ADMIN")

                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/products", true)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }
}
