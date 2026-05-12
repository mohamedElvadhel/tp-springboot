package com.example.tp_web_dynamique.shop.controller;

import com.example.tp_web_dynamique.shop.model.Product;
import com.example.tp_web_dynamique.shop.service.ProductService;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductWebController {

    private final ProductService productService;

    public ProductWebController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public String list(Model model, Authentication auth) {
        boolean authenticated = auth != null && auth.isAuthenticated() && !(auth instanceof AnonymousAuthenticationToken);
        boolean isAdmin = authenticated && auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"));

        model.addAttribute("authenticated", authenticated);
        model.addAttribute("isAdmin", isAdmin);
        model.addAttribute("products", productService.getAvailableProducts());

        return "products/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model, Authentication auth) {
        Product product = productService.getById(id);
        if (product == null) return "redirect:/products";

        boolean authenticated = auth != null && auth.isAuthenticated() && !(auth instanceof AnonymousAuthenticationToken);
        boolean isAdmin = authenticated && auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"));

        if (!isAdmin && (product.getStock() == null || product.getStock() <= 0)) {
            return "redirect:/products";
        }

        model.addAttribute("product", product);
        model.addAttribute("authenticated", authenticated);
        model.addAttribute("isAdmin", isAdmin);
        return "products/detail";
    }
}