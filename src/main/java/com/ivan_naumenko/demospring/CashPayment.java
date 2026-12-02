package com.ivan_naumenko.demospring;

import org.springframework.stereotype.Service;

@Service
public class CashPayment implements PaymentService {
    @Override
    public void pay(int amount) {
        System.out.println("оплата наличкой: " + amount);
    }
}
