package com.justicecraving.backend.controller;

import com.justicecraving.backend.dto.response.ApiResponse;
import com.justicecraving.backend.service.AnalyticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Analytics Controller
 * Provides admin dashboard analytics
 */
@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Analytics", description = "Admin dashboard analytics endpoints")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @GetMapping("/dashboard")
    @Operation(summary = "Get dashboard statistics", description = "Retrieve comprehensive dashboard stats")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getDashboardStats() {
        Map<String, Object> stats = analyticsService.getDashboardStats();
        return ResponseEntity.ok(ApiResponse.success("Dashboard stats retrieved successfully", stats));
    }

    @GetMapping("/revenue/days/{days}")
    @Operation(summary = "Get revenue by days", description = "Get revenue statistics for last N days")
    public ResponseEntity<ApiResponse<Map<String, ?>>> getRevenueByDays(@PathVariable int days) {
        Map<String, ?> revenue = analyticsService.getRevenueByDays(days);
        return ResponseEntity.ok(ApiResponse.success("Revenue data retrieved successfully", revenue));
    }

    @GetMapping("/orders/days/{days}")
    @Operation(summary = "Get orders by days", description = "Get order count for last N days")
    public ResponseEntity<ApiResponse<Map<String, ?>>> getOrdersByDays(@PathVariable int days) {
        Map<String, ?> orders = analyticsService.getOrdersByDays(days);
        return ResponseEntity.ok(ApiResponse.success("Orders data retrieved successfully", orders));
    }

    @GetMapping("/best-selling")
    @Operation(summary = "Get best selling items", description = "Get top selling food items")
    public ResponseEntity<ApiResponse<?>> getBestSellingItems() {
        var items = analyticsService.getBestSellingItems();
        return ResponseEntity.ok(ApiResponse.success("Best selling items retrieved successfully", items));
    }

    @GetMapping("/report")
    @Operation(summary = "Get comprehensive report", description = "Get complete analytics report")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getComprehensiveReport() {
        Map<String, Object> report = analyticsService.getComprehensiveReport();
        return ResponseEntity.ok(ApiResponse.success("Analytics report generated successfully", report));
    }
}
