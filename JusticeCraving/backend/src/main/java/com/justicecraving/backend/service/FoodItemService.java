package com.justicecraving.backend.service;

import com.justicecraving.backend.dto.request.FoodItemRequest;
import com.justicecraving.backend.exception.BadRequestException;
import com.justicecraving.backend.exception.ResourceNotFoundException;
import com.justicecraving.backend.model.Category;
import com.justicecraving.backend.model.FoodItem;
import com.justicecraving.backend.repository.CategoryRepository;
import com.justicecraving.backend.repository.FoodItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Food Item Service
 * Manages menu items
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class FoodItemService {

    private final FoodItemRepository foodItemRepository;
    private final CategoryRepository categoryRepository;

    /**
     * Get all available food items
     */
    public List<FoodItem> getAllAvailableFoodItems() {
        return foodItemRepository.findByIsAvailableTrue();
    }

    /**
     * Get all food items (admin)
     */
    public List<FoodItem> getAllFoodItems() {
        return foodItemRepository.findAll();
    }

    /**
     * Get food items by category
     */
    public List<FoodItem> getFoodItemsByCategory(Long categoryId) {
        return foodItemRepository.findByCategoryIdAndIsAvailableTrue(categoryId);
    }

    /**
     * Get featured food items
     */
    public List<FoodItem> getFeaturedFoodItems() {
        return foodItemRepository.findByIsFeaturedTrueAndIsAvailableTrue();
    }

    /**
     * Search food items
     */
    public List<FoodItem> searchFoodItems(String query) {
        return foodItemRepository.searchByNameOrDescription(query);
    }

    /**
     * Get food item by ID
     */
    public FoodItem getFoodItemById(Long id) {
        return foodItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FoodItem", "id", id));
    }

    /**
     * Create new food item (admin)
     */
    @Transactional
    public FoodItem createFoodItem(FoodItemRequest request) {
        log.info("Creating new food item: {}", request.getName());

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", request.getCategoryId()));

        FoodItem foodItem = FoodItem.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .category(category)
                .imageUrl(request.getImageUrl())
                .isAvailable(request.getIsAvailable())
                .isVegetarian(request.getIsVegetarian())
                .isVegan(request.getIsVegan())
                .isSpicy(request.getIsSpicy())
                .preparationTimeMinutes(request.getPreparationTimeMinutes())
                .calories(request.getCalories())
                .isFeatured(request.getIsFeatured())
                .discountPercentage(request.getDiscountPercentage())
                .build();

        return foodItemRepository.save(foodItem);
    }

    /**
     * Update food item (admin)
     */
    @Transactional
    public FoodItem updateFoodItem(Long id, FoodItemRequest request) {
        log.info("Updating food item: {}", id);

        FoodItem foodItem = getFoodItemById(id);

        if (request.getCategoryId() != null) {
            Category category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category", "id", request.getCategoryId()));
            foodItem.setCategory(category);
        }

        if (request.getName() != null)
            foodItem.setName(request.getName());
        if (request.getDescription() != null)
            foodItem.setDescription(request.getDescription());
        if (request.getPrice() != null)
            foodItem.setPrice(request.getPrice());
        if (request.getImageUrl() != null)
            foodItem.setImageUrl(request.getImageUrl());
        if (request.getIsAvailable() != null)
            foodItem.setIsAvailable(request.getIsAvailable());
        if (request.getIsVegetarian() != null)
            foodItem.setIsVegetarian(request.getIsVegetarian());
        if (request.getIsVegan() != null)
            foodItem.setIsVegan(request.getIsVegan());
        if (request.getIsSpicy() != null)
            foodItem.setIsSpicy(request.getIsSpicy());
        if (request.getPreparationTimeMinutes() != null)
            foodItem.setPreparationTimeMinutes(request.getPreparationTimeMinutes());
        if (request.getCalories() != null)
            foodItem.setCalories(request.getCalories());
        if (request.getIsFeatured() != null)
            foodItem.setIsFeatured(request.getIsFeatured());
        if (request.getDiscountPercentage() != null)
            foodItem.setDiscountPercentage(request.getDiscountPercentage());

        return foodItemRepository.save(foodItem);
    }

    /**
     * Delete food item (admin)
     */
    @Transactional
    public void deleteFoodItem(Long id) {
        log.info("Deleting food item: {}", id);
        FoodItem foodItem = getFoodItemById(id);
        foodItemRepository.delete(foodItem);
    }

    /**
     * Get top rated food items
     */
    public List<FoodItem> getTopRatedFoodItems() {
        return foodItemRepository.findTopRatedItems();
    }

    /**
     * Get vegetarian food items
     */
    public List<FoodItem> getVegetarianFoodItems() {
        return foodItemRepository.findByIsVegetarianTrueAndIsAvailableTrue();
    }
}
