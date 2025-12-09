package com.example.restaurant.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
public class RestaurantController {

    @GetMapping("/menu")
    public List<String> getMenu() {
        return Arrays.asList("Pizza", "Burger", "Pasta");
    }

    @PostMapping("/order")
    public String placeOrder(@RequestBody String order) {
        return "Order placed: " + order;
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        // In real scenario, validate from JSON file in Git repo
        if ("admin".equals(username) && "password".equals(password)) {
            return "Login successful";
        }
        return "Invalid credentials";
    }
}