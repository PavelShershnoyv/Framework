package ru.developer.framework.service;

import org.springframework.stereotype.Component;

@Component
public class CreditCardPaymentService implements PaymentService {
    @Override
    public void processPayment() {
        System.out.println("Processing credit card payment");
    }
}
