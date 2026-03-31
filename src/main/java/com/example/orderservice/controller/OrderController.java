package com.example.orderservice.controller;

import com.example.orderservice.client.UserClient;
import com.example.orderservice.client.ProductClient;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final UserClient userClient;
    private final ProductClient productClient;

    public OrderController(UserClient userClient, ProductClient productClient) {
        this.userClient = userClient;
        this.productClient = productClient;
    }

    @GetMapping("/{userId}/{productId}")
    public String placeOrder(@PathVariable int userId, @PathVariable int productId) {

        String user = userClient.getUser(userId);
        String product = productClient.getProduct(productId);

        return "Order placed for: " + user + " | " + product;
    }

}