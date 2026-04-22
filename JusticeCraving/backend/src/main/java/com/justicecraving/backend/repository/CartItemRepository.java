package com.justicecraving.backend.repository;

import com.justicecraving.backend.model.Cart;
import com.justicecraving.backend.model.CartItem;
import com.justicecraving.backend.model.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    Optional<CartItem> findByCartAndFoodItem(Cart cart, FoodItem foodItem);

    Optional<CartItem> findByCartIdAndFoodItemId(Long cartId, Long foodItemId);

    void deleteByCartId(Long cartId);
}
