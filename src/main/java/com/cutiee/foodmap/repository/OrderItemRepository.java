package com.cutiee.foodmap.repository;

import com.cutiee.foodmap.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}

