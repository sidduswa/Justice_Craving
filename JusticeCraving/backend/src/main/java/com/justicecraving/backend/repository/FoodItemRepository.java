package com.justicecraving.backend.repository;

import com.justicecraving.backend.model.Category;
import com.justicecraving.backend.model.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FoodItemRepository extends JpaRepository<FoodItem, Long>, JpaSpecificationExecutor<FoodItem> {

    List<FoodItem> findByIsAvailableTrue();

    List<FoodItem> findByCategoryAndIsAvailableTrue(Category category);

    List<FoodItem> findByCategoryIdAndIsAvailableTrue(Long categoryId);

    List<FoodItem> findByIsFeaturedTrueAndIsAvailableTrue();

    List<FoodItem> findByIsVegetarianTrueAndIsAvailableTrue();

    List<FoodItem> findByIsVeganTrueAndIsAvailableTrue();

    @Query("SELECT f FROM FoodItem f WHERE f.isAvailable = true AND " +
            "(LOWER(f.name) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(f.description) LIKE LOWER(CONCAT('%', :query, '%')))")
    List<FoodItem> searchByNameOrDescription(String query);

    @Query("SELECT f FROM FoodItem f WHERE f.isAvailable = true ORDER BY f.averageRating DESC")
    List<FoodItem> findTopRatedItems();

    @Query("SELECT f FROM FoodItem f JOIN f.reviews r WHERE f.isAvailable = true " +
            "GROUP BY f.id ORDER BY COUNT(r) DESC")
    List<FoodItem> findMostReviewedItems();
}
