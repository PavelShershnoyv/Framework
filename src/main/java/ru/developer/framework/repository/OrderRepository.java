package ru.developer.framework.repository;

import org.springframework.stereotype.Component;

@Component
public class OrderRepository {
    public void saveOrder(String order) {
        System.out.println("Saving order: " + order);
    }

}
