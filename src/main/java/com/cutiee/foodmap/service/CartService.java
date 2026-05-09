package com.cutiee.foodmap.service;

import com.cutiee.foodmap.entity.*;
import com.cutiee.foodmap.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final FoodItemRepository foodItemRepository;

    public CartService(CartRepository cartRepository,
                       CartItemRepository cartItemRepository,
                       FoodItemRepository foodItemRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.foodItemRepository = foodItemRepository;
    }

    // Create cart
    public Cart createCart(User user) {
        Cart cart = new Cart();
        cart.setUser(user);
        return cartRepository.save(cart);
    }

    // Add item to cart
    public CartItem addToCart(Long cartId, Long foodId, int qty) {
        Cart cart = cartRepository.findById(cartId).orElseThrow();
        FoodItem food = foodItemRepository.findById(foodId).orElseThrow();

        CartItem item = new CartItem();
        item.setCart(cart);
        item.setFoodItem(food);
        item.setQuantity(qty);

        return cartItemRepository.save(item);
    }

    // View cart items
    public List<CartItem> getCartItems(Long cartId) {
        return cartItemRepository.findByCartId(cartId);
    }
}