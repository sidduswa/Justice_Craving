package com.justicecraving.backend.repository;

import com.justicecraving.backend.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    List<OrderItem> findByOrderId(Long orderId);

    @Query("SELECT oi.foodItem.id, oi.foodItem.name, SUM(oi.quantity) as totalSold " +
            "FROM OrderItem oi " +
            "WHERE oi.order.status = 'DELIVERED' " +
            "GROUP BY oi.foodItem.id, oi.foodItem.name " +
            "ORDER BY totalSold DESC")
    List<Object[]> findBestSellingItems();

    @Query("SELECT oi.foodItem.id, oi.foodItem.name, SUM(oi.quantity) as totalSold " +
            "FROM OrderItem oi " +
            "WHERE oi.order.status = 'DELIVERED' AND " +
            "oi.order.createdAt BETWEEN :startDate AND :endDate " +
            "GROUP BY oi.foodItem.id, oi.foodItem.name " +
            "ORDER BY totalSold DESC")
    List<Object[]> findBestSellingItemsBetweenDates(@Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate);
}
