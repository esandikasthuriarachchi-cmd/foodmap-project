package com.cutiee.foodmap.controller;

import com.cutiee.foodmap.entity.Cart;
import com.cutiee.foodmap.entity.CartItem;
import com.cutiee.foodmap.entity.User;
import com.cutiee.foodmap.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
@CrossOrigin
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Create cart for user
    @PostMapping("/create")
    public Cart createCart(@RequestBody User user) {
        return cartService.createCart(user);
    }

    // Add item to cart
    @PostMapping("/add")
    public CartItem addToCart(@RequestParam Long cartId,
                              @RequestParam Long foodId,
                              @RequestParam int qty) {
        return cartService.addToCart(cartId, foodId, qty);
    }

    // View cart items
    @GetMapping("/{cartId}")
    public List<CartItem> getCartItems(@PathVariable Long cartId) {
        return cartService.getCartItems(cartId);
    }
}