package ru.developer.framework.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.developer.framework.repository.OrderRepository;

@Component
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    public void placeOrder(String order) {
        orderRepository.saveOrder(order);
    }

}
