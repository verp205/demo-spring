package com.ivan_naumenko.demospring.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("dev")
@Service
public class CashPayment implements PaymentService {
    @Override
    public void pay(long amount) {
        System.out.println("оплата наличкой: " + amount);
    }
}
