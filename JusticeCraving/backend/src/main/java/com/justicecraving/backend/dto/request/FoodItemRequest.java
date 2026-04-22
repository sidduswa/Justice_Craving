package com.justicecraving.backend.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodItemRequest {

    @NotBlank(message = "Name is required")
    private String name;

    private String description;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    private BigDecimal price;

    @NotNull(message = "Category ID is required")
    private Long categoryId;

    private String imageUrl;

    private Boolean isAvailable = true;

    private Boolean isVegetarian = false;

    private Boolean isVegan = false;

    private Boolean isSpicy = false;

    private Integer preparationTimeMinutes;

    private Integer calories;

    private Boolean isFeatured = false;

    private BigDecimal discountPercentage = BigDecimal.ZERO;
}
