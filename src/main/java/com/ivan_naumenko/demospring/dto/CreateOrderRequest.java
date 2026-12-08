package com.ivan_naumenko.demospring.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateOrderRequest(
        @NotBlank String productName,
        @NotNull @Positive Long amount
)
{}