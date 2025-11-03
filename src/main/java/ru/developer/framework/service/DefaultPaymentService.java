package ru.developer.framework.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class DefaultPaymentService implements PaymentService{

    @Override
    public void processPayment() {
        System.out.println("Processing payment through DefaultPaymentService");
    }
}
