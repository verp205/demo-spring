package com.ivan_naumenko.demospring;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Primary
@Service
public class CardPayment implements PaymentService {
    @Override
    public void pay(int amount) {
        System.out.println("оплата картой: " + amount);
    }
}
