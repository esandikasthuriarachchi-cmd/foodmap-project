package com.cutiee.foodmap.entity;

import jakarta.persistence.*;
import lombok.Data;
import com.cutiee.foodmap.entity.Cart;
import com.cutiee.foodmap.entity.FoodItem;

@Data
@Entity
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantity;

    @ManyToOne
    private Cart cart;

    @ManyToOne
    private FoodItem foodItem;
}