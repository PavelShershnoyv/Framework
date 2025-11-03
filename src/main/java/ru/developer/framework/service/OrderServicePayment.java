package ru.developer.framework.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderServicePayment {
    private final PaymentService paymentService;

    @Autowired
    public OrderServicePayment(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void checkout() {
        paymentService.processPayment();
    }

}
