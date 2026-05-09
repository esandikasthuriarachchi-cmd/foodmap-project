package com.cutiee.foodmap.repository;

import com.cutiee.foodmap.entity.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodItemRepository extends JpaRepository<FoodItem, Long> {
}