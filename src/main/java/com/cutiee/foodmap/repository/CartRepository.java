package com.cutiee.foodmap.repository;

import com.cutiee.foodmap.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {
}