package com.example.tp_web_dynamique.shop.controller;

import com.example.tp_web_dynamique.shop.model.Product;
import com.example.tp_web_dynamique.shop.service.ProductService;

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
    public String list(Model model) {
        model.addAttribute("products", productService.getAvailableProducts());
        return "products/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model, Authentication auth) {
        Product product = productService.getById(id);
        if (product == null) return "redirect:/products";

        boolean isAdmin = auth != null
                && auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"));

        // Les non-admins ne voient pas les produits en rupture
        if (!isAdmin && (product.getStock() == null || product.getStock() <= 0)) {
            return "redirect:/products";
        }

        model.addAttribute("product", product);
        return "products/detail";
    }
}
