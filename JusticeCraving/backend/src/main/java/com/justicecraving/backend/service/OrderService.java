package com.justicecraving.backend.service;

import com.justicecraving.backend.dto.request.PlaceOrderRequest;
import com.justicecraving.backend.exception.BadRequestException;
import com.justicecraving.backend.exception.ResourceNotFoundException;
import com.justicecraving.backend.model.*;
import com.justicecraving.backend.repository.*;
import com.justicecraving.backend.security.UserDetailsImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Order Service
 * Handles order placement and management
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final CouponRepository couponRepository;
    private final PaymentRepository paymentRepository;

    private static final BigDecimal DELIVERY_FEE = new BigDecimal("5.00");
    private static final BigDecimal TAX_RATE = new BigDecimal("0.10"); // 10%

    /**
     * Place an order from cart
     */
    @Transactional
    public Order placeOrder(PlaceOrderRequest request) {
        log.info("Placing order for user");

        User user = getCurrentUser();
        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new BadRequestException("Cart is empty"));

        if (cart.getItems().isEmpty()) {
            throw new BadRequestException("Cannot place order with empty cart");
        }

        // Create order
        Order order = Order.builder()
                .orderNumber(generateOrderNumber())
                .user(user)
                .status(OrderStatus.PENDING)
                .deliveryAddress(request.getDeliveryAddress())
                .phoneNumber(request.getPhoneNumber())
                .notes(request.getNotes())
                .subtotal(cart.getTotalAmount())
                .deliveryFee(DELIVERY_FEE)
                .build();

        // Apply coupon if provided
        if (request.getCouponCode() != null && !request.getCouponCode().isBlank()) {
            applyCoupon(order, request.getCouponCode());
        } else {
            order.setDiscountAmount(BigDecimal.ZERO);
        }

        // Calculate tax and total
        BigDecimal taxableAmount = order.getSubtotal().subtract(order.getDiscountAmount());
        order.setTaxAmount(taxableAmount.multiply(TAX_RATE));
        order.calculateTotal();

        // Set estimated delivery time
        order.setEstimatedDeliveryTimeMinutes(45); // Default 45 minutes

        // Save order
        order = orderRepository.save(order);

        // Copy cart items to order items
        for (CartItem cartItem : cart.getItems()) {
            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .foodItem(cartItem.getFoodItem())
                    .foodItemName(cartItem.getFoodItem().getName())
                    .quantity(cartItem.getQuantity())
                    .price(cartItem.getPrice())
                    .subtotal(cartItem.getSubtotal())
                    .build();
            order.getItems().add(orderItem);
        }

        order = orderRepository.save(order);

        // Create payment record
        Payment payment = Payment.builder()
                .order(order)
                .amount(order.getTotalAmount())
                .status(PaymentStatus.PENDING)
                .paymentMethod(request.getPaymentMethod())
                .transactionId(UUID.randomUUID().toString())
                .build();
        paymentRepository.save(payment);

        // Clear cart
        cart.getItems().clear();
        cart.calculateTotals();
        cartRepository.save(cart);

        // Update order status to PLACED
        order.setStatus(OrderStatus.PLACED);
        orderRepository.save(order);

        log.info("Order placed successfully: {}", order.getOrderNumber());
        return order;
    }

    /**
     * Apply coupon to order
     */
    private void applyCoupon(Order order, String couponCode) {
        Coupon coupon = couponRepository.findValidCouponByCode(couponCode, LocalDateTime.now())
                .orElseThrow(() -> new BadRequestException("Invalid or expired coupon code"));

        BigDecimal discount = coupon.calculateDiscount(order.getSubtotal());

        if (discount.compareTo(BigDecimal.ZERO) == 0) {
            throw new BadRequestException("Order does not meet minimum amount for this coupon");
        }

        order.setCoupon(coupon);
        order.setDiscountAmount(discount);

        // Increment coupon usage
        coupon.setUsageCount(coupon.getUsageCount() + 1);
        couponRepository.save(coupon);

        log.info("Coupon {} applied. Discount: {}", couponCode, discount);
    }

    /**
     * Get user's order history
     */
    public List<Order> getOrderHistory() {
        User user = getCurrentUser();
        return orderRepository.findByUserIdOrderByCreatedAtDesc(user.getId());
    }

    /**
     * Get order by ID
     */
    public Order getOrderById(Long orderId) {
        User user = getCurrentUser();
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));

        // Check if order belongs to user (unless user is admin)
        if (!order.getUser().getId().equals(user.getId()) && !isAdmin()) {
            throw new BadRequestException("Access denied to this order");
        }

        return order;
    }

    /**
     * Get order by order number
     */
    public Order getOrderByOrderNumber(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "orderNumber", orderNumber));
    }

    /**
     * Update order status (admin only)
     */
    @Transactional
    public Order updateOrderStatus(Long orderId, OrderStatus newStatus) {
        log.info("Updating order {} status to {}", orderId, newStatus);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));

        order.setStatus(newStatus);

        // Update payment status if order is delivered
        if (newStatus == OrderStatus.DELIVERED) {
            order.getPayment().setStatus(PaymentStatus.COMPLETED);
            order.getPayment().setPaymentDate(LocalDateTime.now());
        }

        return orderRepository.save(order);
    }

    /**
     * Get all orders (admin only)
     */
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    /**
     * Get orders by status (admin only)
     */
    public List<Order> getOrdersByStatus(OrderStatus status) {
        return orderRepository.findByStatus(status);
    }

    /**
     * Cancel order
     */
    @Transactional
    public Order cancelOrder(Long orderId) {
        Order order = getOrderById(orderId);

        if (order.getStatus() == OrderStatus.DELIVERED) {
            throw new BadRequestException("Cannot cancel delivered order");
        }

        if (order.getStatus() == OrderStatus.CANCELLED) {
            throw new BadRequestException("Order is already cancelled");
        }

        order.setStatus(OrderStatus.CANCELLED);
        order.getPayment().setStatus(PaymentStatus.REFUNDED);

        return orderRepository.save(order);
    }

    /**
     * Generate unique order number
     */
    private String generateOrderNumber() {
        return "JC" + System.currentTimeMillis();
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
