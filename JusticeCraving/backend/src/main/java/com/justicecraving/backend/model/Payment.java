package com.justicecraving.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Payment Entity
 * Represents payment transactions for orders
 */
@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false, unique = true)
    private Order order;

    @Column(name = "transaction_id", unique = true)
    private String transactionId;

    @NotNull
    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private PaymentStatus status = PaymentStatus.PENDING;

    @Column(name = "payment_method")
    private String paymentMethod; // e.g., CARD, CASH, UPI

    @Column(name = "payment_provider")
    private String paymentProvider; // e.g., STRIPE, RAZORPAY

    @Column(name = "payment_date")
    private LocalDateTime paymentDate;

    @Column(name = "failure_reason")
    private String failureReason;

    @Column(columnDefinition = "TEXT")
    private String metadata; // Additional payment metadata in JSON format
}
