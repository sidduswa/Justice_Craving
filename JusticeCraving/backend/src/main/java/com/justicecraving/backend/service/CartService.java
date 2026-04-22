package com.justicecraving.backend.service;

import com.justicecraving.backend.dto.request.AddToCartRequest;
import com.justicecraving.backend.exception.BadRequestException;
import com.justicecraving.backend.exception.ResourceNotFoundException;
import com.justicecraving.backend.model.*;
import com.justicecraving.backend.repository.CartItemRepository;
import com.justicecraving.backend.repository.CartRepository;
import com.justicecraving.backend.repository.FoodItemRepository;
import com.justicecraving.backend.repository.UserRepository;
import com.justicecraving.backend.security.UserDetailsImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Cart Service
 * Manages shopping cart operations
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final FoodItemRepository foodItemRepository;
    private final UserRepository userRepository;

    /**
     * Get current user's cart
     */
    public Cart getOrCreateCart() {
        User user = getCurrentUser();
        return cartRepository.findByUser(user)
                .orElseGet(() -> createCart(user));
    }

    /**
     * Create a new cart for user
     */
    @Transactional
    private Cart createCart(User user) {
        Cart cart = Cart.builder()
                .user(user)
                .build();
        return cartRepository.save(cart);
    }

    /**
     * Add item to cart
     */
    @Transactional
    public Cart addToCart(AddToCartRequest request) {
        log.info("Adding item {} to cart", request.getFoodItemId());

        Cart cart = getOrCreateCart();
        FoodItem foodItem = foodItemRepository.findById(request.getFoodItemId())
                .orElseThrow(() -> new ResourceNotFoundException("FoodItem", "id", request.getFoodItemId()));

        if (!foodItem.getIsAvailable()) {
            throw new BadRequestException("Food item is not available");
        }

        // Check if item already exists in cart
        CartItem cartItem = cartItemRepository
                .findByCartAndFoodItem(cart, foodItem)
                .orElse(null);

        if (cartItem != null) {
            // Update quantity if item exists
            cartItem.setQuantity(cartItem.getQuantity() + request.getQuantity());
        } else {
            // Create new cart item
            cartItem = CartItem.builder()
                    .cart(cart)
                    .foodItem(foodItem)
                    .quantity(request.getQuantity())
                    .build();
            cart.getItems().add(cartItem);
        }

        cartItemRepository.save(cartItem);
        cart.calculateTotals();
        return cartRepository.save(cart);
    }

    /**
     * Update cart item quantity
     */
    @Transactional
    public Cart updateCartItemQuantity(Long cartItemId, Integer quantity) {
        log.info("Updating cart item {} quantity to {}", cartItemId, quantity);

        if (quantity < 1) {
            throw new BadRequestException("Quantity must be at least 1");
        }

        Cart cart = getOrCreateCart();
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new ResourceNotFoundException("CartItem", "id", cartItemId));

        if (!cartItem.getCart().getId().equals(cart.getId())) {
            throw new BadRequestException("Cart item does not belong to your cart");
        }

        cartItem.setQuantity(quantity);
        cartItemRepository.save(cartItem);

        cart.calculateTotals();
        return cartRepository.save(cart);
    }

    /**
     * Remove item from cart
     */
    @Transactional
    public Cart removeFromCart(Long cartItemId) {
        log.info("Removing cart item {}", cartItemId);

        Cart cart = getOrCreateCart();
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new ResourceNotFoundException("CartItem", "id", cartItemId));

        if (!cartItem.getCart().getId().equals(cart.getId())) {
            throw new BadRequestException("Cart item does not belong to your cart");
        }

        cart.getItems().remove(cartItem);
        cartItemRepository.delete(cartItem);

        cart.calculateTotals();
        return cartRepository.save(cart);
    }

    /**
     * Clear entire cart
     */
    @Transactional
    public void clearCart() {
        log.info("Clearing cart");
        Cart cart = getOrCreateCart();
        cartItemRepository.deleteByCartId(cart.getId());
        cart.getItems().clear();
        cart.calculateTotals();
        cartRepository.save(cart);
    }

    /**
     * Get current authenticated user
     */
    private User getCurrentUser() {
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        return userRepository.findById(userDetails.getId())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userDetails.getId()));
    }
}
