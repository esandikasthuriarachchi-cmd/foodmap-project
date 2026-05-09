package com.cutiee.foodmap.service;

import com.cutiee.foodmap.entity.FoodItem;
import com.cutiee.foodmap.repository.FoodItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class FoodItemService {
    private static final Logger logger =
            LoggerFactory.getLogger(FoodItemService.class);

    private final FoodItemRepository foodItemRepository;

    public FoodItemService(FoodItemRepository foodItemRepository) {
        this.foodItemRepository = foodItemRepository;
    }

    public FoodItem addFoodItem(FoodItem foodItem) {
        logger.info("Adding food item");
        return foodItemRepository.save(foodItem);
    }

    public List<FoodItem> getAllFoodItems() {
        return foodItemRepository.findAll();
    }

    public void deleteFoodItem(Long id) {
        foodItemRepository.deleteById(id);
    }

    public FoodItem updateFoodItem(Long id, FoodItem foodItem) {
        foodItem.setId(id);
        return foodItemRepository.save(foodItem);
    }
}
