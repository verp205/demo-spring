package com.ivan_naumenko.demospring.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

public record CreateOrderRequest(
    @NotEmpty String productName,
    @NotEmpty @Positive Long amount
)
{}