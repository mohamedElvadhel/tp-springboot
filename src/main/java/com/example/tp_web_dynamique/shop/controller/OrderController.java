package com.example.tp_web_dynamique.shop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.tp_web_dynamique.shop.service.OrderService;

import java.security.Principal;

@Controller
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/buy/{productId}")
    public String buy(@PathVariable Long productId,
                      @RequestParam Integer quantity,
                      Principal principal,
                      RedirectAttributes redirectAttributes) {
        try {
            orderService.buyProduct(productId, quantity, principal);
            redirectAttributes.addFlashAttribute("success", "Commande passée avec succès !");
            return "redirect:/orders/my";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/products/" + productId;
        } catch (IllegalStateException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/products/" + productId;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de l'achat.");
            return "redirect:/products";
        }
    }

    @GetMapping("/orders/my")
    public String myOrders(Principal principal, Model model) {
        model.addAttribute("orders", orderService.getMyOrders(principal));
        return "orders/my-orders";
    }

    @GetMapping("/orders/all")
    public String allOrders(Model model) {
        model.addAttribute("orders", orderService.getAllOrders());
        return "orders/all-orders";
    }
}
