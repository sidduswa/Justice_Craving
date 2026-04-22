package com.justicecraving.backend.controller;

import com.justicecraving.backend.dto.response.ApiResponse;
import com.justicecraving.backend.model.Review;
import com.justicecraving.backend.service.ReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Review Controller
 * Manages food item reviews
 */
@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
@Tag(name = "Reviews", description = "Food item review management endpoints")
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping("/food-item/{foodItemId}")
    @Operation(summary = "Get reviews for food item", description = "Get all approved reviews for a food item")
    public ResponseEntity<ApiResponse<List<Review>>> getReviewsForFoodItem(@PathVariable Long foodItemId) {
        List<Review> reviews = reviewService.getReviewsForFoodItem(foodItemId);
        return ResponseEntity.ok(ApiResponse.success("Reviews retrieved successfully", reviews));
    }

    @PostMapping("/food-item/{foodItemId}")
    @PreAuthorize("isAuthenticated()")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Add review", description = "Add a review for a food item")
    public ResponseEntity<ApiResponse<Review>> addReview(
            @PathVariable Long foodItemId,
            @RequestParam Integer rating,
            @RequestParam(required = false) String comment) {
        Review review = reviewService.addReview(foodItemId, rating, comment);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Review added successfully", review));
    }

    @GetMapping("/my-reviews")
    @PreAuthorize("isAuthenticated()")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Get my reviews", description = "Get current user's reviews")
    public ResponseEntity<ApiResponse<List<Review>>> getMyReviews() {
        List<Review> reviews = reviewService.getUserReviews();
        return ResponseEntity.ok(ApiResponse.success("Your reviews retrieved successfully", reviews));
    }

    @DeleteMapping("/{reviewId}")
    @PreAuthorize("isAuthenticated()")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Delete review", description = "Delete a review")
    public ResponseEntity<ApiResponse<String>> deleteReview(@PathVariable Long reviewId) {
        reviewService.deleteReview(reviewId);
        return ResponseEntity.ok(ApiResponse.success("Review deleted successfully"));
    }

    // Admin endpoints

    @GetMapping("/admin/all")
    @PreAuthorize("hasRole('ADMIN')")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Get all reviews", description = "Get all reviews (Admin only)")
    public ResponseEntity<ApiResponse<List<Review>>> getAllReviews() {
        List<Review> reviews = reviewService.getAllReviews();
        return ResponseEntity.ok(ApiResponse.success("All reviews retrieved successfully", reviews));
    }

    @GetMapping("/admin/pending")
    @PreAuthorize("hasRole('ADMIN')")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Get pending reviews", description = "Get pending reviews for approval (Admin only)")
    public ResponseEntity<ApiResponse<List<Review>>> getPendingReviews() {
        List<Review> reviews = reviewService.getPendingReviews();
        return ResponseEntity.ok(ApiResponse.success("Pending reviews retrieved successfully", reviews));
    }

    @PatchMapping("/admin/{reviewId}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Approve review", description = "Approve a pending review (Admin only)")
    public ResponseEntity<ApiResponse<Review>> approveReview(@PathVariable Long reviewId) {
        Review review = reviewService.approveReview(reviewId);
        return ResponseEntity.ok(ApiResponse.success("Review approved successfully", review));
    }
}
