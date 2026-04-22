package com.justicecraving.backend.service;

import com.justicecraving.backend.model.OrderStatus;
import com.justicecraving.backend.model.UserRole;
import com.justicecraving.backend.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Analytics Service
 * Provides dashboard analytics and statistics
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final FoodItemRepository foodItemRepository;
    private final OrderItemRepository orderItemRepository;
    private final ReviewRepository reviewRepository;

    /**
     * Get dashboard overview statistics
     */
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        // Total revenue
        BigDecimal totalRevenue = orderRepository.getTotalRevenue();
        stats.put("totalRevenue", totalRevenue != null ? totalRevenue : BigDecimal.ZERO);

        // Total orders
        Long totalOrders = orderRepository.count();
        stats.put("totalOrders", totalOrders);

        // Total customers
        Long totalCustomers = userRepository.countByRole(UserRole.USER);
        stats.put("totalCustomers", totalCustomers);

        // Pending orders
        Long pendingOrders = orderRepository.countByStatus(OrderStatus.PENDING);
        stats.put("pendingOrders", pendingOrders);

        // Orders in preparation
        Long preparingOrders = orderRepository.countByStatus(OrderStatus.PREPARING);
        stats.put("preparingOrders", preparingOrders);

        // Orders out for delivery
        Long deliveringOrders = orderRepository.countByStatus(OrderStatus.OUT_FOR_DELIVERY);
        stats.put("deliveringOrders", deliveringOrders);

        // Today's orders
        LocalDateTime startOfDay = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        LocalDateTime endOfDay = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);
        Long todayOrders = orderRepository.countOrdersBetweenDates(startOfDay, endOfDay);
        stats.put("todayOrders", todayOrders);

        // Today's revenue
        BigDecimal todayRevenue = orderRepository.getRevenueBetweenDates(startOfDay, endOfDay);
        stats.put("todayRevenue", todayRevenue != null ? todayRevenue : BigDecimal.ZERO);

        // Total menu items
        Long totalMenuItems = foodItemRepository.count();
        stats.put("totalMenuItems", totalMenuItems);

        // Total reviews
        Long totalReviews = reviewRepository.count();
        stats.put("totalReviews", totalReviews);

        return stats;
    }

    /**
     * Get revenue for last N days
     */
    public Map<String, BigDecimal> getRevenueByDays(int days) {
        Map<String, BigDecimal> revenueMap = new HashMap<>();

        for (int i = days - 1; i >= 0; i--) {
            LocalDate date = LocalDate.now().minusDays(i);
            LocalDateTime start = LocalDateTime.of(date, LocalTime.MIN);
            LocalDateTime end = LocalDateTime.of(date, LocalTime.MAX);

            BigDecimal revenue = orderRepository.getRevenueBetweenDates(start, end);
            revenueMap.put(date.toString(), revenue != null ? revenue : BigDecimal.ZERO);
        }

        return revenueMap;
    }

    /**
     * Get order count for last N days
     */
    public Map<String, Long> getOrdersByDays(int days) {
        Map<String, Long> ordersMap = new HashMap<>();

        for (int i = days - 1; i >= 0; i--) {
            LocalDate date = LocalDate.now().minusDays(i);
            LocalDateTime start = LocalDateTime.of(date, LocalTime.MIN);
            LocalDateTime end = LocalDateTime.of(date, LocalTime.MAX);

            Long orders = orderRepository.countOrdersBetweenDates(start, end);
            ordersMap.put(date.toString(), orders != null ? orders : 0L);
        }

        return ordersMap;
    }

    /**
     * Get best selling items
     */
    public List<Object[]> getBestSellingItems() {
        return orderItemRepository.findBestSellingItems();
    }

    /**
     * Get best selling items for date range
     */
    public List<Object[]> getBestSellingItemsForDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return orderItemRepository.findBestSellingItemsBetweenDates(startDate, endDate);
    }

    /**
     * Get comprehensive analytics report
     */
    public Map<String, Object> getComprehensiveReport() {
        Map<String, Object> report = new HashMap<>();

        // Dashboard stats
        report.put("overview", getDashboardStats());

        // Revenue trends (last 7 days)
        report.put("revenueByDay", getRevenueByDays(7));

        // Order trends (last 7 days)
        report.put("ordersByDay", getOrdersByDays(7));

        // Best selling items
        report.put("bestSellingItems", getBestSellingItems());

        return report;
    }
}
