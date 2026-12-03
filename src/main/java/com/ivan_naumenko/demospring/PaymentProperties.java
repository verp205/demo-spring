package com.ivan_naumenko.demospring;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "payment")
public record PaymentProperties (Integer amount, String currency)
{}
