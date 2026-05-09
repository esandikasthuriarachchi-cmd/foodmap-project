package com.cutiee.foodmap.service;

import com.cutiee.foodmap.entity.Order;
import com.cutiee.foodmap.entity.OrderItem;
import com.cutiee.foodmap.entity.User;
import com.cutiee.foodmap.entity.FoodItem;
import com.cutiee.foodmap.repository.OrderRepository;
import com.cutiee.foodmap.repository.OrderItemRepository;
import com.cutiee.foodmap.repository.FoodItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final FoodItemRepository foodItemRepository;

    public OrderService(OrderRepository orderRepository,
                        OrderItemRepository orderItemRepository,
                        FoodItemRepository foodItemRepository) {

        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.foodItemRepository = foodItemRepository;
    }

    // Create order
    public Order createOrder(User user) {

        Order order = new Order();
        order.setUser(user);
        order.setStatus("PLACED");

        return orderRepository.save(order);
    }

    // Add item to order
    public OrderItem addOrderItem(Long orderId, Long foodId, int qty) {

        Order order = orderRepository.findById(orderId).orElseThrow();

        FoodItem food = foodItemRepository.findById(foodId).orElseThrow();

        OrderItem item = new OrderItem();

        item.setOrder(order);
        item.setFoodItem(food);
        item.setQuantity(qty);

        return orderItemRepository.save(item);
    }

    // View orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
