package com.justicecraving.backend.controller;

import com.justicecraving.backend.dto.request.FoodItemRequest;
import com.justicecraving.backend.dto.response.ApiResponse;
import com.justicecraving.backend.model.FoodItem;
import com.justicecraving.backend.service.FoodItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Food Item Controller
 * Manages food menu items
 */
@RestController
@RequestMapping("/api/food-items")
@RequiredArgsConstructor
@Tag(name = "Food Items", description = "Food menu management endpoints")
public class FoodItemController {

    private final FoodItemService foodItemService;

    @GetMapping
    @Operation(summary = "Get all available food items", description = "Retrieve all available food items")
    public ResponseEntity<ApiResponse<List<FoodItem>>> getAllFoodItems() {
        List<FoodItem> items = foodItemService.getAllAvailableFoodItems();
        return ResponseEntity.ok(ApiResponse.success("Food items retrieved successfully", items));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get food item by ID", description = "Retrieve a specific food item")
    public ResponseEntity<ApiResponse<FoodItem>> getFoodItemById(@PathVariable Long id) {
        FoodItem item = foodItemService.getFoodItemById(id);
        return ResponseEntity.ok(ApiResponse.success("Food item retrieved successfully", item));
    }

    @GetMapping("/category/{categoryId}")
    @Operation(summary = "Get food items by category", description = "Retrieve food items in a specific category")
    public ResponseEntity<ApiResponse<List<FoodItem>>> getFoodItemsByCategory(@PathVariable Long categoryId) {
        List<FoodItem> items = foodItemService.getFoodItemsByCategory(categoryId);
        return ResponseEntity.ok(ApiResponse.success("Food items retrieved successfully", items));
    }

    @GetMapping("/featured")
    @Operation(summary = "Get featured food items", description = "Retrieve featured/highlighted food items")
    public ResponseEntity<ApiResponse<List<FoodItem>>> getFeaturedmodItems() {
        List<FoodItem> items = foodItemService.getFeaturedFoodItems();
        return ResponseEntity.ok(ApiResponse.success("Featured items retrieved successfully", items));
    }

    @GetMapping("/search")
    @Operation(summary = "Search food items", description = "Search food items by name or description")
    public ResponseEntity<ApiResponse<List<FoodItem>>> searchFoodItems(@RequestParam String query) {
        List<FoodItem> items = foodItemService.searchFoodItems(query);
        return ResponseEntity.ok(ApiResponse.success("Search results retrieved successfully", items));
    }

    @GetMapping("/vegetarian")
    @Operation(summary = "Get vegetarian food items", description = "Retrieve vegetarian food items")
    public ResponseEntity<ApiResponse<List<FoodItem>>> getVegetarianFoodItems() {
        List<FoodItem> items = foodItemService.getVegetarianFoodItems();
        return ResponseEntity.ok(ApiResponse.success("Vegetarian items retrieved successfully", items));
    }

    @GetMapping("/top-rated")
    @Operation(summary = "Get top rated food items", description = "Retrieve highest rated food items")
    public ResponseEntity<ApiResponse<List<FoodItem>>> getTopRatedFoodItems() {
        List<FoodItem> items = foodItemService.getTopRatedFoodItems();
        return ResponseEntity.ok(ApiResponse.success("Top rated items retrieved successfully", items));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Create food item", description = "Create a new food menu item (Admin only)")
    public ResponseEntity<ApiResponse<FoodItem>> createFoodItem(@Valid @RequestBody FoodItemRequest request) {
        FoodItem item = foodItemService.createFoodItem(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Food item created successfully", item));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Update food item", description = "Update an existing food item (Admin only)")
    public ResponseEntity<ApiResponse<FoodItem>> updateFoodItem(
            @PathVariable Long id,
            @Valid @RequestBody FoodItemRequest request) {
        FoodItem item = foodItemService.updateFoodItem(id, request);
        return ResponseEntity.ok(ApiResponse.success("Food item updated successfully", item));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Delete food item", description = "Delete a food item (Admin only)")
    public ResponseEntity<ApiResponse<String>> deleteFoodItem(@PathVariable Long id) {
        foodItemService.deleteFoodItem(id);
        return ResponseEntity.ok(ApiResponse.success("Food item deleted successfully"));
    }
}
