package com.cutiee.foodmap.repository;

import com.cutiee.foodmap.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}