package com.ivan_naumenko.demospring.dto;

public record OrderResponse(
        Long id,
        String productName,
        Long amount
)
{}
