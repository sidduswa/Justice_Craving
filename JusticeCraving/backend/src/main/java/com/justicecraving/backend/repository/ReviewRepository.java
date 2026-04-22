package com.justicecraving.backend.repository;

import com.justicecraving.backend.model.FoodItem;
import com.justicecraving.backend.model.Review;
import com.justicecraving.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByFoodItem(FoodItem foodItem);

    List<Review> findByFoodItemId(Long foodItemId);

    List<Review> findByFoodItemIdAndIsApprovedTrue(Long foodItemId);

    List<Review> findByUser(User user);

    List<Review> findByUserId(Long userId);

    List<Review> findByIsApprovedFalse();

    Optional<Review> findByUserIdAndFoodItemId(Long userId, Long foodItemId);

    Boolean existsByUserIdAndFoodItemId(Long userId, Long foodItemId);

    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.foodItem.id = :foodItemId AND r.isApproved = true")
    Double getAverageRatingForFoodItem(Long foodItemId);

    @Query("SELECT COUNT(r) FROM Review r WHERE r.foodItem.id = :foodItemId AND r.isApproved = true")
    Long countApprovedReviewsForFoodItem(Long foodItemId);
}
