package com.tissue.tissuecompany.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderRequestDTO {

    @NotBlank(message = "Token number is required")
    private String tokenNumber;

    private String productName;

    @NotNull(message = "Tissue quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer tissueQuantity;

    @NotNull(message = "Total price is required")
    @Min(value = 0, message = "Price cannot be negative")
    private Double totalPrice;

    private String deliveryStatus;
}