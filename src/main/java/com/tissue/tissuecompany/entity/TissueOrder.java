package com.tissue.tissuecompany.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Data
public class TissueOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    private String productName;

    @NotNull(message = "Tissue quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer tissueQuantity;

    @NotNull(message = "Total price is required")
    @Min(value = 0, message = "Price cannot be negative")
    private Double totalPrice;

    private String deliveryStatus = "PENDING";

    private java.time.LocalDateTime orderDate;
    private java.time.LocalDateTime deliveryDate;

    private Integer reviewRating;
    private String reviewComment;
}