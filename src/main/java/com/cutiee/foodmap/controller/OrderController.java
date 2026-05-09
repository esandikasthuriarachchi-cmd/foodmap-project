package com.cutiee.foodmap.controller;

import com.cutiee.foodmap.entity.Order;
import com.cutiee.foodmap.entity.OrderItem;
import com.cutiee.foodmap.entity.User;
import com.cutiee.foodmap.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@CrossOrigin
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Create order
    @PostMapping("/create")
    public Order createOrder(@RequestBody User user) {
        return orderService.createOrder(user);
    }

    // Add item to order
    @PostMapping("/add")
    public OrderItem addOrderItem(@RequestParam Long orderId,
                                  @RequestParam Long foodId,
                                  @RequestParam int qty) {

        return orderService.addOrderItem(orderId, foodId, qty);
    }

    // View all orders
    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }
}
