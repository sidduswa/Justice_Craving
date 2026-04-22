package com.justicecraving.backend.service;

import com.justicecraving.backend.exception.BadRequestException;
import com.justicecraving.backend.exception.ResourceNotFoundException;
import com.justicecraving.backend.model.FoodItem;
import com.justicecraving.backend.model.Review;
import com.justicecraving.backend.model.User;
import com.justicecraving.backend.repository.FoodItemRepository;
import com.justicecraving.backend.repository.ReviewRepository;
import com.justicecraving.backend.repository.UserRepository;
import com.justicecraving.backend.security.UserDetailsImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Review Service
 * Manages food item reviews and ratings
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final FoodItemRepository foodItemRepository;
    private final UserRepository userRepository;

    /**
     * Add a review for a food item
     */
    @Transactional
    public Review addReview(Long foodItemId, Integer rating, String comment) {
        log.info("Adding review for food item: {}", foodItemId);

        User user = getCurrentUser();
        FoodItem foodItem = foodItemRepository.findById(foodItemId)
                .orElseThrow(() -> new ResourceNotFoundException("FoodItem", "id", foodItemId));

        // Check if user already reviewed this item
        if (reviewRepository.existsByUserIdAndFoodItemId(user.getId(), foodItemId)) {
            throw new BadRequestException("You have already reviewed this item");
        }

        // Validate rating
        if (rating < 1 || rating > 5) {
            throw new BadRequestException("Rating must be between 1 and 5");
        }

        Review review = Review.builder()
                .user(user)
                .foodItem(foodItem)
                .rating(rating)
                .comment(comment)
                .isApproved(true) // Auto-approve for now
                .build();

        review = reviewRepository.save(review);

        // Update food item average rating
        updateFoodItemRating(foodItem);

        return review;
    }

    /**
     * Get reviews for a food item
     */
    public List<Review> getReviewsForFoodItem(Long foodItemId) {
        return reviewRepository.findByFoodItemIdAndIsApprovedTrue(foodItemId);
    }

    /**
     * Get all reviews (admin)
     */
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    /**
     * Get pending reviews (admin)
     */
    public List<Review> getPendingReviews() {
        return reviewRepository.findByIsApprovedFalse();
    }

    /**
     * Get user's reviews
     */
    public List<Review> getUserReviews() {
        User user = getCurrentUser();
        return reviewRepository.findByUserId(user.getId());
    }

    /**
     * Approve review (admin)
     */
    @Transactional
    public Review approveReview(Long reviewId) {
        log.info("Approving review: {}", reviewId);

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Review", "id", reviewId));

        review.setIsApproved(true);
        review = reviewRepository.save(review);

        // Update food item rating
        updateFoodItemRating(review.getFoodItem());

        return review;
    }

    /**
     * Delete review
     */
    @Transactional
    public void deleteReview(Long reviewId) {
        log.info("Deleting review: {}", reviewId);

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Review", "id", reviewId));

        User user = getCurrentUser();
        if (!review.getUser().getId().equals(user.getId()) && !isAdmin()) {
            throw new BadRequestException("You can only delete your own reviews");
        }

        FoodItem foodItem = review.getFoodItem();
        reviewRepository.delete(review);

        // Update food item rating
        updateFoodItemRating(foodItem);
    }

    /**
     * Update food item average rating and review count
     */
    private void updateFoodItemRating(FoodItem foodItem) {
        Double avgRating = reviewRepository.getAverageRatingForFoodItem(foodItem.getId());
        Long reviewCount = reviewRepository.countApprovedReviewsForFoodItem(foodItem.getId());

        foodItem.setAverageRating(avgRating != null ? avgRating : 0.0);
        foodItem.setTotalReviews(reviewCount != null ? reviewCount.intValue() : 0);

        foodItemRepository.save(foodItem);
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

    /**
     * Check if current user is admin
     */
    private boolean isAdmin() {
        return SecurityContextHolder.getContext()
                .getAuthentication()
                .getAuthorities()
                .stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));
    }
}
